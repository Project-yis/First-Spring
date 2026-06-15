package com.spring.spring_test.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

/**
 * @author 周开源
 * time: 2026/6/15 20:40
 * @version 1.0
 */
@Controller
public class FirstController {
    @RequestMapping(value = "firstSpring",method = RequestMethod.GET)
    public String GETFirstSpring(){
        return "通过GET请求完成第一个Srping练习";
    }

    @RequestMapping(value = "firstSpring",method = RequestMethod.POST)
    public String POSTFirstSpring(){
        return "通过POST请求完成第二个Srping练习";
    }

}
