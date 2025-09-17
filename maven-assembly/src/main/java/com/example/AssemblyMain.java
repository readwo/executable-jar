package com.example;

import com.alibaba.fastjson.JSONObject;

import java.util.ArrayList;
import java.util.List;

/**
 * 带依赖的简单项目
 * <p> 会生成 xxx-jar-with-dependencies.jar，可以直接运行
 * <p> xxx.jar 不能运行
 *  by  zhang.Z  <p>
 *  2024-07-05
 */
public class AssemblyMain {
    public static void main(String[] args) {
        List<Integer> list =  new ArrayList<>();

        for (int i = 0; i < 10; i++) {
            list.add(i);
        }
        System.out.println(JSONObject.toJSONString(list));
    }
}
