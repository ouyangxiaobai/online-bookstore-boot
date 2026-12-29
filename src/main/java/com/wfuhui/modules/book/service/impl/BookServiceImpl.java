package com.wfuhui.modules.book.service.impl;

import java.util.*;
import java.util.stream.Collectors;

import com.alibaba.fastjson.JSON;
import com.wfuhui.modules.sys.entity.SysUserEntity;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.wfuhui.modules.book.dao.BookDao;
import com.wfuhui.modules.book.dao.BookPicDao;
import com.wfuhui.modules.book.dao.ChapterDao;
import com.wfuhui.modules.book.entity.BookEntity;
import com.wfuhui.modules.book.entity.BookPicEntity;
import com.wfuhui.modules.book.entity.ChapterEntity;
import com.wfuhui.modules.book.service.BookService;


@Service("bookService")
public class BookServiceImpl implements BookService {
	@Autowired
	private BookDao bookDao;
	@Autowired
	private BookPicDao bookPicDao;
	@Autowired
	private ChapterDao chapterDao;
	
	@Override
	public BookEntity queryObject(Integer id){
		String[] picUrls = bookPicDao.queryByBookId(id);
		BookEntity book = bookDao.queryObject(id);
		book.setPicUrls(picUrls);
		List<ChapterEntity> chapterList = chapterDao.queryByBookId(id);
		book.setChapterList(chapterList);
		return book;
	}
	
	@Override
	public List<BookEntity> queryList(Map<String, Object> map){
		if(map==null){
			List<BookEntity> bookList = bookDao.queryList(map);
			return bookList;
		}
		SysUserEntity p= JSON.parseObject((String)map.get("user"),SysUserEntity.class);
		if(map.get("categoryId")!=null && ((String)map.get("categoryId")).equals("9")){
			if(p==null){
				map.put("categoryId",-1);
				List<BookEntity> bookList = bookDao.getGoodsByhit();
				return bookList;
			}
			List<BookEntity> user=RecommendTopic(p.getId());
			return user;
		}else{
			List<BookEntity> bookList = bookDao.queryList(map);
			return bookList;
		}

	}

	public List<BookEntity> RecommendTopic(Long uid) {
		if (uid == null) {
			List<BookEntity> goodsList = bookDao.getGoodsByhit();
			return goodsList;
		}

		List<Long> userList = bookDao.getAllUserIDlist();
		int N = userList.size();

		double[][] sparseMatrix = new double[N][N];
		Map<Long, Integer> userID = new HashMap<>();
		Map<Integer, Long> idUser = new HashMap<>();

		Map<Long, Integer> userItemLength = new HashMap<>();
		Map<Long, Set<Long>> itemUserCollection = new HashMap<>();
		Set<Long> items = new HashSet<>();

		buildUserItemMatrix(userList, userID, idUser, itemUserCollection, items, userItemLength, sparseMatrix);

		int recommendUserId = userID.get(uid);
		calculateAndPrintSimilarities(recommendUserId, sparseMatrix, idUser);

		Map<Long, Double> itemRecommendDegree = calculateItemRecommendDegrees(uid, items, itemUserCollection, sparseMatrix, userID, userItemLength);

		System.out.println("TopicID, Recommendation Degree\n" + itemRecommendDegree);

		return getTopRecommendedGoods(itemRecommendDegree);
	}

	private void buildUserItemMatrix(List<Long> userList, Map<Long, Integer> userID, Map<Integer, Long> idUser,
									 Map<Long, Set<Long>> itemUserCollection, Set<Long> items,
									 Map<Long, Integer> userItemLength, double[][] sparseMatrix) {
		for (int i = 0; i < userList.size(); i++) {
			Long user = userList.get(i);
			userID.put(user, i);
			idUser.put(i, user);

			List<Long> itemList = bookDao.getTopicIDlistByUserID(user);
			userItemLength.put(user, itemList.size());

			for (Long topic : itemList) {
				items.add(topic);
				itemUserCollection.computeIfAbsent(topic, k -> new HashSet<>()).add(user);
			}
		}

		calculateSparseMatrix(userList, itemUserCollection, sparseMatrix, userID);
	}

	private void calculateSparseMatrix(List<Long> userList, Map<Long, Set<Long>> itemUserCollection,
									   double[][] sparseMatrix, Map<Long, Integer> userID) {
		for (Set<Long> commonUsers : itemUserCollection.values()) {
			for (Long userU : commonUsers) {
				for (Long userV : commonUsers) {
					if (!userU.equals(userV)) {
						sparseMatrix[userID.get(userU)][userID.get(userV)] += 1;
					}
				}
			}
		}
	}

	private void calculateAndPrintSimilarities(int recommendUserId, double[][] sparseMatrix, Map<Integer, Long> idUser) {
		for (int j = 0; j < sparseMatrix.length; j++) {
			if (j != recommendUserId) {
				System.out.println(idUser.get(recommendUserId) + "--" + idUser.get(j) + " Similarity: "
						+ sparseMatrix[recommendUserId][j]
						/ Math.sqrt(Math.max(1, sparseMatrix[recommendUserId][recommendUserId]) * Math.max(1, sparseMatrix[j][j]))
				);
			}
		}
	}

	private Map<Long, Double> calculateItemRecommendDegrees(Long uid, Set<Long> items,
															  Map<Long, Set<Long>> itemUserCollection,
															  double[][] sparseMatrix, Map<Long, Integer> userID,
															  Map<Long, Integer> userItemLength) {
		Map<Long, Double> itemRecommendDegree = new HashMap<>();

		for (Long item : items) {
			Set<Long> users = itemUserCollection.get(item);
			if (!users.contains(uid)) {
				double recommendDegree = calculateRecommendDegree(uid, users, sparseMatrix, userID, userItemLength);
				itemRecommendDegree.put(item, recommendDegree);
			}
		}

		return itemRecommendDegree;
	}

	private double calculateRecommendDegree(Long uid, Set<Long> users, double[][] sparseMatrix,
											Map<Long, Integer> userID, Map<Long, Integer> userItemLength) {
		return users.stream()
				.mapToDouble(user -> {
					int uidIndex = userID.get(uid);
					int userIndex = userID.get(user);

					double similarityDenominator = Math.sqrt(userItemLength.get(uid) * userItemLength.get(user));

					// Check if the denominator is a positive number and not zero before calculating similarity
					if (similarityDenominator > 0.0 && !Double.isNaN(similarityDenominator)) {
						return sparseMatrix[uidIndex][userIndex] / similarityDenominator;
					} else {
						return 0.0; // or set to another default value
					}
				})
				.sum();
	}



	private List<BookEntity> getTopRecommendedGoods(Map<Long, Double> itemRecommendDegree) {
		List<Long> topItems = itemRecommendDegree.entrySet().stream()
				.sorted((entry1, entry2) -> entry2.getValue().compareTo(entry1.getValue()))
				.map(Map.Entry::getKey)
				.collect(Collectors.toList());

		List<Long> additionalItems = bookDao.findIDOrderByDate().stream()
				.filter(item -> !topItems.contains(item))
				.limit(Math.max(0, 5 - topItems.size()))
				.collect(Collectors.toList());


		topItems.addAll(additionalItems);

		System.out.println(topItems);
		return bookDao.findByTopicidIn(topItems);
	}

	@Override
	public int queryTotal(Map<String, Object> map){
		return bookDao.queryTotal(map);
	}
	
	@Override
	public void save(BookEntity book){
		bookDao.save(book);
		if (book.getPicUrls() != null) {
			String[] picUrls = book.getPicUrls();
			for (String picUrl : picUrls) {
				BookPicEntity bookPic = new BookPicEntity();
				bookPic.setBookId(book.getId());
				bookPic.setPicUrl(picUrl);
				bookPicDao.save(bookPic);
			}
		}
	}
	
	@Override
	public void update(BookEntity book){
		if (book.getPicUrls() != null) {
			String[] picUrls = bookPicDao.queryByBookId(book.getId());
			boolean e = isQualsPic(picUrls, book.getPicUrls());
			if (!e) {
				bookPicDao.deleteByBookId(book.getId());
				for (String picUrl : book.getPicUrls()) {
					BookPicEntity bookPic = new BookPicEntity();
					bookPic.setBookId(book.getId());
					bookPic.setPicUrl(picUrl);
					bookPicDao.save(bookPic);
				}
			}
		}
		bookDao.update(book);
	}
	
	private boolean isQualsPic(String[] picUrls, String[] picUrls2) {
		if (picUrls.length == picUrls2.length) {
			for (int i = 0; i < picUrls.length; i++) {
				if (!picUrls[i].equals(picUrls2[i])) {
					return false;
				}
			}
			return true;
		}
		return false;
	}
	
	@Override
	public void delete(Integer id){
		bookDao.delete(id);
	}
	
	@Override
	public void deleteBatch(Integer[] ids){
		bookDao.deleteBatch(ids);
	}
	
	@Override
	public void updateStatus(Integer status, Integer[] ids) {
		bookDao.updateStatus(status, ids);
	}

	@Override
	public List<BookEntity> queryListHistory() {
		return bookDao.queryListHistory();
	}

	@Override
	public List<BookEntity> queryListEvaluate() {
		return bookDao.queryListEvaluate();
	}
}
