请求域：跟随请求走的一个储存空间，负责储存数据，在用一次请求之间传递数据

哪些可以操作请求域？
复杂参数Map，Model均可给请求域加入数据
HttpServletRequest：请求本身，可以操作请求，请求域是请求的一部分，自然可以操作请求域
map.put()   传入k-v
model.addAttribute()   传入k-v
httpServeletRequest.setAttribute  传入k-v


forward：可以实现跳转，即不切换网页，把请求交给另外一个方法处理
与@ReponseBody冲突，responsebody会将返回变为文本（josn）
使用：return ”forward：方法全路径“

如何取出请求域中的值？
@RequestAttribute：负责取出请求域中的值并赋值
同样，HttpServletRequest也可以取出
@ RequestAttribute（”请求域中key“）
httpServletRequest.getAttribute（”请求域中key“）