@SpringBootApplication = @SpringBootConfiguration（声明为配置类） + @EnableAutoConfiguration（按需引入自动配置类） + @ComponentScan（扫描）
@SpringBootConfiguration：本质上就是@Configuration，声明配置类
Spring.run():自动加载需要的依赖包，（）内放入配置类作为主类，识别到了@SpringBootApplication的@EnableAutoConfiguration，加载依赖
返回的依赖放入对象，调用对象getbean方法即可获取对象