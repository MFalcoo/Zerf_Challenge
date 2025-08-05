package com.example.demo1;

public class Node {
    String name;
    Directory parent;

    public Node(String name, Directory parent) {
        this.name = name;
        this.parent = parent;
    }

    public String getPath() {
        if (parent == null) return "/";
        if (parent.parent == null) return "/" + name;
        return parent.getPath() + "/" + name;
    }

    public String getName() {
        return name;
    }

}
