package com.taobao.alivfssdk.fresco.common.file;

import java.io.File;
import java.io.IOException;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class FileTree {
    public static boolean deleteContents(File file) {
        File[] fileArrListFiles = file.listFiles();
        boolean zDeleteRecursively = true;
        if (fileArrListFiles != null) {
            for (File file2 : fileArrListFiles) {
                zDeleteRecursively &= deleteRecursively(file2);
            }
        }
        return zDeleteRecursively;
    }

    public static boolean deleteRecursively(File file) {
        if (file.isDirectory()) {
            deleteContents(file);
        }
        return file.delete();
    }

    public static void walkFileTree(File file, FileTreeVisitor fileTreeVisitor) throws IOException {
        walkFileTree(file, fileTreeVisitor, 0);
    }

    public static void walkFileTree(File file, FileTreeVisitor fileTreeVisitor, int i12) {
        if (i12 > 10) {
            return;
        }
        fileTreeVisitor.preVisitDirectory(file);
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles != null) {
            for (File file2 : fileArrListFiles) {
                if (file2.isDirectory()) {
                    walkFileTree(file2, fileTreeVisitor, i12 + 1);
                } else {
                    fileTreeVisitor.visitFile(file2);
                }
            }
        }
        fileTreeVisitor.postVisitDirectory(file);
    }
}
