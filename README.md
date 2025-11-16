本项目是 [system_monitor](https://github.com/lithium514/system_monitor) 的配套http服务器  
## 用法
查询最新数据
<pre>curl http://localhost:25800/api/monitor/data/latest</pre>
查询服务状态
<pre>curl http://localhost:25800/api/monitor/status</pre>
## 编译
<pre>
git clone https://github.com/lithium514/MonitorApiService
cd MonitorApiService
mvn compile
mvn package
</pre>
然后就可以使用```java -jar target/MonitorApiService-1.0.0.jar```运行了