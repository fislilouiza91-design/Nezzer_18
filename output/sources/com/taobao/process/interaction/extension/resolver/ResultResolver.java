package com.taobao.process.interaction.extension.resolver;

import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public interface ResultResolver<T> {
    T resolve(List<T> list);
}
