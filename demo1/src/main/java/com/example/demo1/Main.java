package com.example.demo1;

public class Main {
    public static void main(String[] args) {
        FileSystem fs = new FileSystem();

        fs.mkdir("home");
        fs.cd("home");
        fs.mkdir("projects");
        fs.cd("projects");
        fs.touch("readme.txt");
        fs.touch("main.java");
        fs.ls(); // -> readme.txt, main.java
        fs.pwd(); // -> /home/projects
        fs.cd("..");
        fs.pwd(); // -> /home
        fs.rm("projects/main.java");
        fs.cd("projects");
        fs.ls(); // -> readme.txt
    }
}