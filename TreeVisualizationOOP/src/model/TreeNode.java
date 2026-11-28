package model;

import java.util.ArrayList;
import java.util.List;

public class TreeNode {
    public static class Edge {
        private TreeNode target;
        private int weight;

        public Edge(TreeNode target, int weight) {
            this.target = target;
            this.weight = weight;
        }

        public TreeNode getTarget() {
            return target;
        }

        public int getWeight() {
            return weight;
        }

        public void setWeight(int weight) {
            this.weight = weight;
        }
    }

    private int value;
    private List<Edge> edges;

    public TreeNode(int value) {
        this.value = value;
        this.edges = new ArrayList<>();
    }

    public int getValue() {
        return value;
    }

    public void setValue(int value) {
        this.value = value;
    }

    public List<Edge> getEdges() {
        return edges;
    }

    public List<TreeNode> getChildren() {
        List<TreeNode> children = new ArrayList<>();
        for (Edge edge : edges) {
            children.add(edge.getTarget());
        }
        return children;
    }

    public void addChild(TreeNode child, int weight) {
        edges.add(new Edge(child, weight));
    }

    public void removeChild(TreeNode child) {
        edges.removeIf(edge -> edge.getTarget() == child || edge.getTarget().getValue() == child.getValue());
    }

    public Integer getWeightTo(int childValue) {
        for (Edge edge : edges) {
            if (edge.getTarget().getValue() == childValue) {
                return edge.getWeight();
            }
        }
        return null;
    }

    public TreeNode cloneTree() {
        TreeNode copy = new TreeNode(this.value);
        for (Edge edge : this.edges) {
            copy.edges.add(new Edge(edge.getTarget().cloneTree(), edge.getWeight()));
        }
        return copy;
    }
}