package view;

import model.TreeNode;
import javax.swing.*;
import java.awt.*;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class TreeCanvas extends JPanel {
    private TreeNode root;
    private Set<Integer> highlightedNodes = new HashSet<>();

    private static final int NODE_RADIUS = 22;
    private static final int LEVEL_HEIGHT = 85;
    private static final int MIN_HORIZONTAL_GAP = 56;
    private static final int TOP_PADDING = 52;

    private static final Color NORMAL_FILL = new Color(100, 181, 246);
    private static final Color HIGHLIGHT_FILL = new Color(255, 204, 0);
    private static final Color EDGE_COLOR = new Color(70, 80, 90);
    private static final Color WEIGHT_BG = new Color(255, 251, 224);
    private static final Color WEIGHT_BORDER = new Color(210, 140, 40);
    private static final Color WEIGHT_TEXT = new Color(165, 42, 0);

    public TreeCanvas() {
        setBackground(Color.WHITE);
    }

    public void updateState(TreeNode root, Set<Integer> highlighted) {
        this.root = root;
        this.highlightedNodes = (highlighted != null) ? new HashSet<>(highlighted) : new HashSet<>();
        revalidate();
        repaint();
    }

    @Override
    public Dimension getPreferredSize() {
        if (root == null) {
            return new Dimension(680, 460);
        }
        int leaves = Math.max(1, countLeaves(root));
        int depth = getMaxDepth(root);
        int width = Math.max(getWidth() > 0 ? getWidth() : 680, leaves * (MIN_HORIZONTAL_GAP + NODE_RADIUS * 2));
        int height = Math.max(getHeight() > 0 ? getHeight() : 460, TOP_PADDING + (depth + 1) * LEVEL_HEIGHT + 60);
        return new Dimension(width, height);
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        if (root == null) {
            g.setColor(Color.GRAY);
            g.setFont(new Font("Arial", Font.ITALIC, 16));
            g.drawString("Tree is empty. Please select 'Insert' to add root node!", 40, 50);
            return;
        }

        Graphics2D g2 = (Graphics2D) g;
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);

        int canvasWidth = Math.max(getWidth(), getPreferredSize().width);
        int initialOffset = Math.max(canvasWidth / 4, MIN_HORIZONTAL_GAP);
        drawSubtree(g2, root, canvasWidth / 2, TOP_PADDING, initialOffset);
    }

    private void drawSubtree(Graphics2D g2, TreeNode node, int x, int y, int xOffset) {
        List<TreeNode.Edge> edges = node.getEdges();
        int childCount = edges.size();

        if (childCount > 0) {
            int nextOffset = Math.max(xOffset / 2, MIN_HORIZONTAL_GAP);
            int totalSpan = (childCount - 1) * nextOffset;
            int startX = x - totalSpan / 2;

            for (int i = 0; i < childCount; i++) {
                TreeNode.Edge edge = edges.get(i);
                TreeNode child = edge.getTarget();
                int childX = (childCount == 1) ? x : startX + i * nextOffset;
                int childY = y + LEVEL_HEIGHT;

                drawEdgeWithWeight(g2, x, y, childX, childY, edge.getWeight());
                drawSubtree(g2, child, childX, childY, nextOffset);
            }
        }

        drawNode(g2, node, x, y);
    }

    private void drawEdgeWithWeight(Graphics2D g2, int x1, int y1, int x2, int y2, int weight) {
        g2.setColor(EDGE_COLOR);
        g2.setStroke(new BasicStroke(2.0f));
        g2.drawLine(x1, y1, x2, y2);

        String weightLabel = String.valueOf(weight);
        Font weightFont = new Font("Arial", Font.BOLD, 12);
        g2.setFont(weightFont);
        FontMetrics fm = g2.getFontMetrics();

        int textW = fm.stringWidth(weightLabel);
        int textH = fm.getHeight();
        int midX = (x1 + x2) / 2;
        int midY = (y1 + y2) / 2;

        int boxW = textW + 10;
        int boxH = textH + 2;
        int boxX = midX - boxW / 2;
        int boxY = midY - boxH / 2;

        g2.setColor(WEIGHT_BG);
        g2.fillRoundRect(boxX, boxY, boxW, boxH, 8, 8);

        g2.setColor(WEIGHT_BORDER);
        g2.setStroke(new BasicStroke(1.2f));
        g2.drawRoundRect(boxX, boxY, boxW, boxH, 8, 8);

        g2.setColor(WEIGHT_TEXT);
        g2.drawString(weightLabel, midX - textW / 2, boxY + fm.getAscent() + 1);
    }

    private void drawNode(Graphics2D g2, TreeNode node, int x, int y) {
        boolean isHighlighted = highlightedNodes.contains(node.getValue());
        g2.setColor(isHighlighted ? HIGHLIGHT_FILL : NORMAL_FILL);
        g2.fillOval(x - NODE_RADIUS, y - NODE_RADIUS, NODE_RADIUS * 2, NODE_RADIUS * 2);

        g2.setColor(Color.BLACK);
        g2.setStroke(new BasicStroke(isHighlighted ? 2.5f : 2.0f));
        g2.drawOval(x - NODE_RADIUS, y - NODE_RADIUS, NODE_RADIUS * 2, NODE_RADIUS * 2);

        String valueText = String.valueOf(node.getValue());
        Font valueFont = new Font("Arial", Font.BOLD, 14);
        g2.setFont(valueFont);
        FontMetrics fm = g2.getFontMetrics();
        g2.drawString(valueText, x - fm.stringWidth(valueText) / 2, y + fm.getAscent() / 3);
    }

    private int countLeaves(TreeNode node) {
        if (node == null) return 0;
        List<TreeNode> children = node.getChildren();
        if (children.isEmpty()) return 1;
        int sum = 0;
        for (TreeNode child : children) {
            sum += countLeaves(child);
        }
        return sum;
    }

    private int getMaxDepth(TreeNode node) {
        if (node == null) return 0;
        List<TreeNode> children = node.getChildren();
        if (children.isEmpty()) return 0;
        int maxChildDepth = 0;
        for (TreeNode child : children) {
            maxChildDepth = Math.max(maxChildDepth, getMaxDepth(child));
        }
        return maxChildDepth + 1;
    }
}