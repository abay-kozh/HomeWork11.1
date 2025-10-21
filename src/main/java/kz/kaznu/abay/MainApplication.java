package kz.kaznu.abay;

import java.util.List;
import java.util.ArrayList;

// Создаем класс Tree
class Tree {
    private int num;
    public List<Tree> children;

    public Tree(int num) {
        this.num = num;
        this.children = new ArrayList<>();
    }

    public int getNum() {
        return num;
    }

    public List<Tree> getChildren() {
        return children;
    }
}

//Main Application
public class MainApplication {
    public static void main(String[] args) {

        Tree structure = new Tree(0);
        // Задаем ветки
        Tree branch1 = new Tree(1);
        Tree branch2 = new Tree(2);
        Tree branch3 = new Tree(3);
        // Создаем группы
        Tree group11 = new Tree(11);
        Tree group12 = new Tree(12);
        Tree group21 = new Tree(21);
        Tree group22 = new Tree(22);
        Tree group31 = new Tree(31);
        Tree group32 = new Tree(32);
        // Построение иерархии
        structure.children = List.of(branch1, branch2, branch3);
        branch1.children = List.of(group11, group12);
        branch2.children = List.of(group21, group22);
        branch3.children = List.of(group31, group32);

        structureOfTree(structure, " ");
    }

    public static void structureOfTree(Tree item, String prefix) {
        System.out.println(prefix + "-> " + item.getNum());
        for (Tree child : item.getChildren()) {
            structureOfTree(child, prefix + "\t");
        }
    }
}
