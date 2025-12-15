package org.example;

import java.util.ArrayList;
import java.util.List;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
        System.out.printf("Hello and welcome!");

        for (int i = 1; i <= 5; i++) {
            //TIP Press <shortcut actionId="Debug"/> to start debugging your code. We have set one <icon src="AllIcons.Debugger.Db_set_breakpoint"/> breakpoint
            // for you, but you can always add more by pressing <shortcut actionId="ToggleLineBreakpoint"/>.
            System.out.println("i = " + i);
        }
    }

    private static class TreeNodeExample {

        private Integer value;
        private TreeNodeExample leftChild;
        private TreeNodeExample rightChild;

        private List<List<Integer>> treeLayersMap;

        public List<List<Integer>> getTreeLayersMap(TreeNodeExample root) {

            processNode(root, 0);

            return treeLayersMap;
        }

        public void processNode(TreeNodeExample node, Integer layer) {

            if (leftChild == null && rightChild == null) {
                return;
            }

            if (layer.equals(0)) {
                treeLayersMap = new ArrayList<>();
            }


            List<Integer> currentLayerMap

            Integer currentLayer = layer + 1;

        }

        private List<Integer> getLayerMap(Integer layer) {
            if (treeLayersMap.get(layer) == null) {
                List<Integer> layerMap = new ArrayList<>()
            }
        }
    }
}