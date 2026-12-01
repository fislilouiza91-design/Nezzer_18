package com.taobao.message.msgboxtree.debug;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.taobao.message.common.code.Code;
import com.taobao.message.msgboxtree.tree.Node;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Collection;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import m0.b;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class GraphvizTreePrinter {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private static File defaultDir = new File("./");

    public static String getContent(Collection<Node> collection) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-549193110")) {
            return (String) iSurgeon.surgeon$dispatch("-549193110", new Object[]{collection});
        }
        StringBuilder sbA = b.a("digraph G {\nrankdir=LR;\n");
        for (Node node : collection) {
            sbA.append(node.getNodeCode().toDisplayName());
            sbA.append(" [style=");
            if (node.isVirtual()) {
                sbA.append("dotted");
            } else {
                sbA.append("filled");
            }
            sbA.append(", shape=");
            if (node.isSessionNode()) {
                sbA.append("ellipse");
            } else if (node.isFolderNode()) {
                sbA.append("box");
            } else {
                sbA.append("plaintext");
            }
            sbA.append(", fillcolor=");
            if (node.isVisible()) {
                sbA.append("white");
            } else {
                sbA.append("lightgrey");
            }
            sbA.append("];\n");
        }
        for (Node node2 : collection) {
            printNodeLink(node2.getNodeCode(), node2.getParentCode(), sbA);
        }
        sbA.append("}\n");
        return sbA.toString();
    }

    public static String print(List<Node> list) throws Throwable {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-191976102")) {
            return (String) iSurgeon.surgeon$dispatch("-191976102", new Object[]{list});
        }
        String content = getContent(list);
        FileWriter fileWriter = null;
        try {
            try {
                try {
                    FileWriter fileWriter2 = new FileWriter(new File(defaultDir, "graphviz-tree-" + new SimpleDateFormat("yyyyMMdd-HH-mm", Locale.getDefault()).format(new Date()) + ".dot"));
                    try {
                        fileWriter2.write(content);
                        fileWriter2.close();
                        return content;
                    } catch (IOException e12) {
                        e = e12;
                        fileWriter = fileWriter2;
                        e.printStackTrace();
                        if (fileWriter != null) {
                            fileWriter.close();
                        }
                        return content;
                    } catch (Throwable th2) {
                        th = th2;
                        fileWriter = fileWriter2;
                        if (fileWriter != null) {
                            try {
                                fileWriter.close();
                            } catch (IOException e13) {
                                e13.printStackTrace();
                            }
                        }
                        throw th;
                    }
                } catch (Throwable th3) {
                    th = th3;
                }
            } catch (IOException e14) {
                e = e14;
            }
        } catch (IOException e15) {
            e15.printStackTrace();
        }
    }

    private static void printNodeLink(Code code, Code code2, StringBuilder sb2) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1192582574")) {
            iSurgeon.surgeon$dispatch("-1192582574", new Object[]{code, code2, sb2});
            return;
        }
        sb2.append(code2 == null ? "" : code2.toDisplayName());
        sb2.append("->");
        sb2.append(code.toDisplayName());
        sb2.append(";\n");
    }

    public static void setDefaultDir(File file) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1779737333")) {
            iSurgeon.surgeon$dispatch("-1779737333", new Object[]{file});
            return;
        }
        defaultDir = file;
        if (file.exists()) {
            return;
        }
        defaultDir.mkdirs();
    }
}
