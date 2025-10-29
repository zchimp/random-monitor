package com.random.monitor.col.platform.controller;

import com.alibaba.fastjson.JSON;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.random.monitor.col.platform.controller.entity.RdmAgentVO;
import com.random.monitor.col.platform.service.RdmAgentService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.ModelAndView;


@Slf4j
@RestController
@RequestMapping("/rdmAgent")
public class RdmAgentController {

    //@Autowired
    //private RdmAgentService rdmAgentService;

    /**
     * 新增或编辑
     */
    @PostMapping("/add")
    public ResponseEntity<Object> add(@Validated @RequestBody RdmAgentVO rdmAgent){
        return null;
    }

    /**
     * 删除
     */
    @PostMapping("/delete")
    public ResponseEntity<Object> delete(int id){
        return null;
    }

    /**
     * 查询
     */
    @PostMapping("/find")
    public ResponseEntity<IPage<RdmAgentVO>> find(int id){
        return null;
    }

    /**
     * 自动分页查询
     */
    @PostMapping("/list")
    public Object list(String searchParams,
                       @RequestParam(required = false, defaultValue = "0") int page,
                       @RequestParam(required = false, defaultValue = "10") int limit) {
        log.info("page:"+page+"-limit:"+limit+"-json:"+ JSON.toJSONString(searchParams));
        return null;
    }

    @GetMapping("/list")
    public ModelAndView listPage(){
        return new ModelAndView("rdmAgent-list");
    }

    @GetMapping("/edit")
    public ModelAndView editPage(int id){
        return null;
    }

    /**
     * 发布/暂停(如不需要请屏蔽)
     */
    @PostMapping("/publish")
    public Object publish(int id,Integer status){
        return null;
    }

    /**
     * 执行(如不需要请屏蔽)
     */
    @PostMapping("/execute")
    public Object execute(){
        return null;
    }
}
