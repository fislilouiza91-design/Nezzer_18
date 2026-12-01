package com.taobao.monitor.impl.data.calculator;

import android.view.View;
import com.taobao.monitor.impl.data.ViewUtils;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class LineTreeCalculator {
    private static final String TAG = "LineTreeCoveredCalculator";
    private final int padding;
    private static final boolean INSERT = true;
    private static final boolean DELETE = false;

    public static class Line {
        private static final int LEFT = 0;
        private static final int POOL_SIZE = 100;
        private static final int RIGHT = 1;
        private static Queue<Line> queue = new LinkedList();
        int direction;
        int end;
        int start;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        int f48975x;

        private Line() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static Line obtain(int i12, int i13, int i14) {
            Line linePoll = queue.poll();
            if (linePoll == null) {
                linePoll = new Line();
            }
            linePoll.f48975x = i12;
            linePoll.start = i13;
            linePoll.end = i14;
            return linePoll;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void recycle() {
            if (queue.size() < 100) {
                queue.add(this);
            }
        }
    }

    public static class LineComparator implements Comparator<Line> {
        private LineComparator() {
        }

        @Override // java.util.Comparator
        public int compare(Line line, Line line2) {
            int i12 = line.f48975x;
            int i13 = line2.f48975x;
            if (i12 < i13) {
                return -1;
            }
            if (i12 == i13) {
                int i14 = line.direction;
                if (i14 == line2.direction) {
                    return 0;
                }
                if (i14 == 0) {
                    return -1;
                }
            }
            return 1;
        }
    }

    public static class Tree {
        int count;
        int end;
        Tree left = null;
        Tree right = null;
        int start;
        int totalLength;

        public Tree(int i12, int i13, int i14) {
            if (i12 > 0) {
                this.totalLength = (i14 - i13) + 1;
            }
            this.count = i12;
            this.start = i13;
            this.end = i14;
        }
    }

    public LineTreeCalculator(int i12) {
        this.padding = i12;
    }

    private List<Line> createLines(int i12, int i13, int i14, int i15, List<ViewInfo> list) {
        ArrayList arrayList = new ArrayList();
        for (ViewInfo viewInfo : list) {
            int iMax = Math.max(i12, viewInfo.top - this.padding);
            int iMin = Math.min(i13, viewInfo.bottom + this.padding);
            if (iMax <= iMin) {
                int i16 = viewInfo.left;
                int i17 = this.padding;
                Line lineObtain = Line.obtain(i16 - i17 >= i14 ? i16 - i17 : i14, iMax, iMin);
                lineObtain.direction = 0;
                int i18 = viewInfo.right + this.padding;
                if (i18 > i15) {
                    i18 = i15;
                }
                Line lineObtain2 = Line.obtain(i18, iMax, iMin);
                lineObtain2.direction = 1;
                arrayList.add(lineObtain);
                arrayList.add(lineObtain2);
            }
        }
        return arrayList;
    }

    private void doTreeAction(Tree tree, Line line, boolean z12) {
        int i12 = tree.start;
        int i13 = tree.end;
        int i14 = line.start;
        if (i14 <= i12 && line.end >= i13) {
            if (z12) {
                tree.count++;
            } else {
                tree.count--;
            }
            Tree tree2 = tree.left;
            if (tree2 != null) {
                doTreeAction(tree2, line, z12);
            }
            Tree tree3 = tree.right;
            if (tree3 != null) {
                doTreeAction(tree3, line, z12);
            }
            if (tree.count > 0) {
                tree.totalLength = (i13 - i12) + 1;
                return;
            }
            tree.totalLength = 0;
            Tree tree4 = tree.left;
            if (tree4 != null) {
                tree.totalLength = tree4.totalLength;
            }
            Tree tree5 = tree.right;
            if (tree5 != null) {
                tree.totalLength += tree5.totalLength;
                return;
            }
            return;
        }
        int i15 = (i12 + i13) / 2;
        if (i15 >= i14) {
            if (tree.left == null) {
                tree.left = new Tree(tree.count, i12, i15);
            }
            doTreeAction(tree.left, line, z12);
        }
        if (i15 < line.end) {
            if (tree.right == null) {
                tree.right = new Tree(tree.count, i15 + 1, tree.end);
            }
            doTreeAction(tree.right, line, z12);
        }
        int minOverDraw = getMinOverDraw(tree);
        tree.count = minOverDraw;
        if (minOverDraw > 0) {
            tree.totalLength = (i13 - i12) + 1;
            return;
        }
        tree.totalLength = 0;
        Tree tree6 = tree.left;
        if (tree6 != null) {
            tree.totalLength = tree6.totalLength;
        }
        Tree tree7 = tree.right;
        if (tree7 != null) {
            tree.totalLength += tree7.totalLength;
        }
    }

    private int getMinOverDraw(Tree tree) {
        Tree tree2 = tree.left;
        Tree tree3 = tree.right;
        return Math.min(tree2 == null ? tree.count : tree2.count, tree3 == null ? tree.count : tree3.count);
    }

    private int innerCalculate(int i12, int i13, List<Line> list) {
        int i14 = 0;
        Tree tree = new Tree(0, i12, i13);
        int i15 = 0;
        for (Line line : list) {
            int i16 = line.f48975x;
            if (i16 > i15) {
                int i17 = tree.totalLength;
                if (i17 > 1) {
                    i14 += (i17 - 1) * (i16 - i15);
                }
                i15 = i16;
            }
            doTreeAction(tree, line, line.direction == 0 ? INSERT : DELETE);
        }
        return i14;
    }

    public float calculate(View view, List<ViewInfo> list, View view2) {
        if (list == null || list.size() == 0) {
            return 0.0f;
        }
        int[] absLocationInWindow = ViewUtils.getAbsLocationInWindow(view, view2);
        int iMax = Math.max(0, absLocationInWindow[1]);
        int iMin = Math.min(ViewUtils.screenHeight, view.getHeight() + absLocationInWindow[1]);
        int iMax2 = Math.max(0, absLocationInWindow[0]);
        int iMin2 = Math.min(ViewUtils.screenWidth, view.getWidth() + absLocationInWindow[0]);
        int i12 = iMin2 - iMax2;
        if (i12 <= 0) {
            i12 = 0;
        }
        int i13 = iMin - iMax;
        int i14 = i12 * (i13 > 0 ? i13 : 0);
        if (i14 == 0) {
            return 0.0f;
        }
        List<Line> listCreateLines = createLines(iMax, iMin, iMax2, iMin2, list);
        if (listCreateLines.size() == 0) {
            return 0.0f;
        }
        Collections.sort(listCreateLines, new LineComparator());
        float fInnerCalculate = (innerCalculate(iMax, iMin, listCreateLines) * 1.0f) / i14;
        for (Line line : listCreateLines) {
            if (line != null) {
                line.recycle();
            }
        }
        return fInnerCalculate;
    }
}
