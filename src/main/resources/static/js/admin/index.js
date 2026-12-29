var vm = new Vue({
	el:'#app',
	data:{
		statistics:{}
	},
	methods: {
		query: function() {
			$.get(baseURL + "statistics/query",{},function(r){
				vm.statistics = r.statistics
				
				$("#main").css("width", $(".content-header").width() - 50);
                // 基于准备好的dom，初始化echarts实例
                var myChart = echarts.init(document.getElementById('main'));

                // 指定图表的配置项和数据
                var option = {
                    title: {
                        text: '近七天阅读数量统计'
                    },
                    tooltip: {},
                    legend: {
                        data:['阅读']
                    },
                    xAxis: {
                        data: r.statistics.historyCountList.map(function(v){return v.createTime})
                    },
                    yAxis: {
                        minInterval: 1,
                    },
                    series: [{
                        name: '阅读数量',
                        type:'line',
                        data: r.statistics.historyCountList.map(function(v){return v.count})
                    }]
                };

                // 使用刚指定的配置项和数据显示图表。
                myChart.setOption(option);

			});
		}
	},
	
	created: function(){
		this.query();
	}
});
