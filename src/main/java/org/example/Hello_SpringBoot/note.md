浏览器输入网址，回应hello，springboot2！

@SpringBootApplication：告诉springboot，这是一个spring应用，类似于componentscan（默认扫描本包），作用的类为主程序
SpringApplication.run：Spring应用启动，放入主程序.class与args（放在主程序main方法中）
@RestController：接受http请求，并将类返回信息作为回应（用于类）
@RequestMapping（/网址）：绑定网址，访问该网址时自动启动该方法（用于方法）