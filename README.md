<h1 align="center" style="margin: 30px 0 30px; font-weight: bold;">RuoYi-Report</h1>
<h4 align="center">基于若依Vue前后端分离框架，增加报表，滑动解锁控件</h4>

## 平台简介

<p>我是吉林长春一名老程序员。</p>
<p>使用过若依框架，jeesite框架，jeecgboot框架，若依plus框架，pig微服务框架，芋道源码等。
开发过办公自动化OA系统，ERP系统，网上商城系统，工业控制等多种行业的软件系统。</p>
<p>经过多个框架的使用，发现若依只适合用来学习，做实际项目，十分麻烦；
而若依plus，jeecgboot，芋道源码，这些框架又十分臃肿，占用内存很大，正式上线往往要16G以上内存，</p>
<p>因此决心在若依基础上只做简单修改，简化代码编写。而后增加了报表，滑动解锁控件，使用hikari作为数据库连接池，</p>
增加websocket实现站内即时消息发送。使用undertow代替tomcat作为web容器，-XX:+UseG1GC使用G1垃圾回收器提高jvm垃圾回收效率。</p>


<p>后端环境： jdk1.8 </p>
<p>前端环境： node.js 20 </p>
<p>数据库： mysql5.7或mysql8</p>
<p>redis：3.2以上</p>

* 前端采用Vue、Element UI。
* 后端采用Spring Boot、Spring Security、Redis & Jwt。
* 权限认证使用Jwt，支持多终端认证系统。
* 支持加载动态权限菜单，多方式轻松权限控制。
* 高效率开发，使用代码生成器可以一键生成前后端代码。

## 内置功能

1.  用户管理：用户是系统操作者，该功能主要完成系统用户配置。
2.  部门管理：配置系统组织机构（公司、部门、小组），树结构展现支持数据权限。
3.  岗位管理：配置系统用户所属担任职务。
4.  菜单管理：配置系统菜单，操作权限，按钮权限标识等。
5.  角色管理：角色菜单权限分配、设置角色按机构进行数据范围权限划分。
6.  字典管理：对系统中经常使用的一些较为固定的数据进行维护。
7.  参数管理：对系统动态配置常用参数。
8.  通知公告：系统通知公告信息发布维护。
9.  操作日志：系统正常操作日志记录和查询；系统异常信息日志记录和查询。
10. 登录日志：系统登录日志记录查询包含登录异常。
11. 在线用户：当前系统中活跃用户状态监控。
12. 定时任务：在线（添加、修改、删除)任务调度包含执行结果日志。
13. 代码生成：前后端代码的生成（java、html、xml、sql）支持CRUD下载 。
14. 系统接口：根据业务代码自动生成相关的api接口文档。
15. 服务监控：监视当前系统CPU、内存、磁盘、堆栈等相关信息。
16. 缓存监控：对系统的缓存信息查询，命令统计等。
17. 在线构建器：拖动表单元素生成相应的HTML代码。
18. 连接池监视：监视当前系统数据库连接池状态，可进行分析SQL找出系统性能瓶颈。

## 登录账号

- admin/admin123  

## 演示图
<img src="images/img01.png"/>
<img src="images/img02.png"/>
<img src="images/img03.png"/>
<img src="images/img04.png"/>
<img src="images/img05.png"/>
<img src="images/img06.png"/>
<img src="images/img07.png"/>
<img src="images/img08.png"/>
<img src="images/img09.png"/>
<img src="images/img10.png"/>
<img src="images/img11.png"/>
<img src="images/dashang.png"/>
<img src="images/weixin.png"/>



