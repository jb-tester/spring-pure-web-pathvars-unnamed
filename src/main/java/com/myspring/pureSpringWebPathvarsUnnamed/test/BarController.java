package com.myspring.pureSpringWebPathvarsUnnamed.test;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.ModelAndView;


@Controller
@RequestMapping("/{top1}/{top2}/{top3}")
public class BarController {

    @RequestMapping(value = "/bar1/{ccc}/{aaa}/{bbb}")
    public ModelAndView bar1(@PathVariable String top2, @PathVariable String aaa, @PathVariable String top1, @PathVariable String bbb, @PathVariable String top3, @PathVariable String ccc) {

        ModelAndView mav = new ModelAndView("bar1");
        mav.addObject("top1", top1);
        mav.addObject("top2", top2);
        mav.addObject("top3", top3);
        mav.addObject("aaa", aaa);
        mav.addObject("bbb", bbb);
        mav.addObject("ccc", ccc);
        return mav;
    }
}
