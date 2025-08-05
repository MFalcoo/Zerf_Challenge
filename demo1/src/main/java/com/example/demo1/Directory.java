package com.example.demo1;
import java.util.List;
import java.util.ArrayList;


class Directory extends Node {
    private List<Node> children;

    public Directory(String name, Directory parent) {
        super(name, parent);
        this.children = new ArrayList<>();
    }

    public boolean add(Node node) {
        if (get(node.name) != null) {
            return false; // Ya existe
        }
        children.add(node);
        return true;
    }

    public Node get(String name) {
        for (Node n : children) {
            if (n.name.equals(name)) return n;
        }
        return null;
    }

    public boolean remove(String name) {
        Node nodeToRemove = get(name);
        if (nodeToRemove != null) {
            children.remove(nodeToRemove);
            return true;
        }
        return false;
    }

    public List<Node> list() {
        return children;
    }
}
