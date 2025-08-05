package com.example.demo1;


public class FileSystem {
    private Directory root;
    private Directory current;

    public FileSystem() {
        // creo raíz y se usa como directorio actual
        root = new Directory("", null);
        current = root;
    }

    // creo nuevo directorio
    public void mkdir(String path) {
        Directory parent = getParentDirectory(path);
        String name = getLastPart(path);

        if (parent.get(name) == null) {
            Directory newDir = new Directory(name, parent);
            parent.add(newDir);
        }
    }

    // creo nuevo archivo
    public void touch(String path) {
        Directory parent = getParentDirectory(path);
        String name = getLastPart(path);

        if (parent.get(name) == null) {
            FileNode newFile = new FileNode(name, parent);
            parent.add(newFile);
        }
    }

    // contenido del directorio actual
    public void ls() {
        for (Node node : current.list()) {
            System.out.println(node.getName());
        }
    }

    // se cambia  al directorio indicado
    public void cd(String path) {
        Directory dirFound = findDirectory(path);
        if (dirFound != null) {
            current = dirFound;
        } else {
            System.out.println("No such directory");
        }
    }

    // muestro path actual
    public void pwd() {
        System.out.println(current.getPath());
    }

    // elimino archivo o directorio
    public void rm(String path) {
        Directory parent = getParentDirectory(path);
        String name = getLastPart(path);
        boolean removed = parent.remove(name);

        if (!removed) {
            System.out.println("No such file or directory");
        }
    }


    // busco directorio padre de un path
    private Directory getParentDirectory(String path) {
        int lastSlash = path.lastIndexOf('/');

        String parentPath;
        if (lastSlash == -1) {
            parentPath = ".";
        } else {
            parentPath = path.substring(0, lastSlash);
        }

        return findDirectory(parentPath);
    }

    // traigo nombre final del path
    private String getLastPart(String path) {
        int lastSlash = path.lastIndexOf('/');
        if (lastSlash == -1) {
            return path;
        } else {
            return path.substring(lastSlash + 1);
        }
    }

    // busca directorio desde un path
    private Directory findDirectory(String path) {
        String[] parts = path.split("/");
        Directory dir;

        if (path.startsWith("/")) {
            dir = root;
        } else {
            dir = current;
        }

        for (String part : parts) {
            if (part.equals("") || part.equals(".")) {
                continue; // mismo directorio
            } else if (part.equals("..")) {
                if (dir.parent != null) {
                    dir = dir.parent;
                }
            } else {
                Node node = dir.get(part);
                if (node instanceof Directory) {
                    dir = (Directory) node;
                } else {
                    return null; // no existe
                }
            }
        }

        return dir;
    }
}
