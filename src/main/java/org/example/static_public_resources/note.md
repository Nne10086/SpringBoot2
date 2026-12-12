静态资源访问：在resources目录下加入static，public，resource其中一个子目录（三个效果一样）
并且在目录下加入静态资源
启动springbioot，浏览器搜索localhost：端口/静态资源名，即可访问
如果Controller与静态资源名一样（Controller将方法返回作为回应），即网址一样，优先Controller，如果不满足，再返回静态资源

网址设置前缀？
加入静态资源前缀：yml文件配置static-path-pattern： /前缀/**
访问时：localhost：端口/前缀/静态资源名
好处：方便以后开发拦截器阻拦（比如未登录与已登录的前缀不同，某些功能不可用，拦截器拦截未登录前缀）


静态资源不想放在static，public，resource下？
yml配置static-locations： classpath:/目录名/
多个目录？ static-locations： [classpath:/目录1/ ， classpath：/目录2/]
以后静态资源只可放在resources下指定目录

设置欢迎页？
静态资源目录下加入index.html文件，<body>中加入<h1>。。。</h1>，访问时即可作为欢迎页面
！！！不可加访问前缀，可以更改静态资源目录

更改网站小图标？
静态资源目录引入图片，命名为favicon.ico,即可自动更改图标