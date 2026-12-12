拦截器接口：HnadlerInterceptor
含有preHandler，前置拦截
postHandler，后置拦截
afterHandler，渲染结束后拦截

1.配置拦截器，实现HandlerInterceptor接口，实现四个方法（登录拦截写在preHandler里面，依靠sisson看有无用户名判断有无登录）
2.把配置放置在容器：@Conffiguration手动加入配置，实现WebMvcConfiguration（定制web的接口），放入配置好的拦截器，设置拦截网页 和 放行网页
（Interceptoregistry，
addinterceptor：添加拦截器
addPathPatterns：设置拦截网页（/**表示所有网页）
excludepatterns：设置放行网页）