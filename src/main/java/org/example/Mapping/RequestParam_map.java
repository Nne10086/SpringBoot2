package org.example.Mapping;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@RestController
public class RequestParam_map {
    @GetMapping("/test")
    public Map<String , Object> test(@RequestParam("id") Integer id ,
                                     @RequestParam("name") String name,
                                     @RequestParam Map<String , Object> m){
        Map<String , Object> map = new HashMap();
        map.put("m" , m);
        return map;
    }
}
