package com.blog.controller;

import com.blog.model.Post;
import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Controller
public class BlogController {

    private final List<Post> posts = new ArrayList<>();

    @PostConstruct
    void initPosts() {
        posts.add(new Post(1, "我的第一篇博客",
                LocalDate.of(2026, 5, 31),
                "这是博客的第一篇文章，聊聊我为什么会开始写博客。",
                "<p>终于开始了！</p><p>一直以来都想搭建一个属于自己的小博客，记录学习和生活中的所思所感。今天终于迈出了第一步。</p><p>这里会分享技术心得、读书笔记，以及一些日常思考。希望自己能坚持下去。</p>"));
        posts.add(new Post(2, "生活的意义",
                LocalDate.of(2026, 5, 30),
                "一些关于生活意义的随想。",
                "<p>生活的意义是什么？这个问题可能每个人都有不同的答案。</p><p>对我来说，生活是一场体验。不是到达某个终点，而是认真度过每一天，感受快乐也接纳痛苦，不断成为更好的自己。</p><p>共勉。</p>"));
        posts.add(new Post(3, "简单之美",
                LocalDate.of(2026, 5, 28),
                "为什么简单往往是最好的选择。",
                "<p>越来越觉得，简单是一种很难得的美。</p><p>无论是写代码、做设计还是日常生活，把复杂的事情变简单，往往比把简单的事情变复杂要困难得多。</p><p>少即是多。保持简洁，保持清晰。</p>"));
    }

    @GetMapping("/")
    public String index(Model model) {
        model.addAttribute("posts", posts);
        return "index";
    }

    @GetMapping("/post/{id}")
    public String post(@PathVariable int id, Model model) {
        Post post = posts.stream().filter(p -> p.getId() == id).findFirst().orElse(null);
        if (post == null) {
            return "redirect:/";
        }
        model.addAttribute("post", post);
        return "post";
    }

    @GetMapping("/about")
    public String about() {
        return "about";
    }
}