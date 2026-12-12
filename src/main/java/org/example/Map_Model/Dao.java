package org.example.Map_Model;


import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletRequest;
import java.util.HashMap;
import java.util.Map;

@SpringBootApplication
@Controller  //声明：接收请求，@RestController=@Controller+@ResponseBody  @ResponseBody返回的数据作为文本，不跳转网页
@RequestMapping("/Controller")
public class Dao {

    @GetMapping("/test1")
    public String test1(Map<String , Object> map ,       //测试map，model，httpservletresquest存入请求域
                        Model model ,
                        HttpServletRequest httpServletRequest){

        map.put("map_put" , "wordl1");  //map放给请求域中加入
        model.addAttribute("model_addAttribute" , "world2");  //model给请求域中加入
        httpServletRequest.setAttribute("httpServletRequest_setAttribute" , "world3");  //httpServletRequest手动给请求域中加入
        return "forward:/Controller/test2";  //交给另外一个方法处理,跳转，所以不用@RestController，含有@ResponseBody，不会跳转
    }

    @GetMapping("/test2")
    @ResponseBody  //返回是一个json
    public Map test2(@RequestAttribute("map_put") String s1 ,        //测试@RequestAttribute取出请求域中值
                     @RequestAttribute("model_addAttribute") String s2 ,
                     HttpServletRequest httpServletRequest){
        Map<String , Object> map = new HashMap();
        map.put("s1" , s1);
        map.put("s2" , s2);
        map.put("httpServletRequest" , httpServletRequest.getAttribute("httpServletRequest_setAttribute"));
        return map;
    }

}
