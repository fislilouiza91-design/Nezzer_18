package com.taobao.message.msgboxtree.repository;

import androidx.annotation.Nullable;
import com.taobao.message.common.code.Code;
import com.taobao.message.common.inter.service.model.CallContext;
import com.taobao.message.common.inter.service.type.FetchType;
import com.taobao.message.msgboxtree.tree.NodeImpl;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public interface NodeRepository {
    @Nullable
    List<NodeImpl> handleNode(String str, List<NodeImpl> list, List<NodeImpl> list2, int i, CallContext callContext);

    @Nullable
    InitResult initNode(String str, Code code, int i, long j, CallContext callContext, String str2);

    @Nullable
    InitSessionResult initSessionList(long j, int i, int i2, String str);

    @Nullable
    QueryPageResult listLinkPathNode(String str, int i, Code code, CallContext callContext);

    QueryStructResult listNode(String str, CallContext callContext);

    QueryStructResult listNode(String str, List<Code> list, boolean z, CallContext callContext);

    @Nullable
    QueryPageResult listNodeContent(String str, Code code, long j, FetchType fetchType, int i, int i2, CallContext callContext);

    @Nullable
    @Deprecated
    QueryPageResult listNodeContent(String str, Code code, long j, FetchType fetchType, int i, CallContext callContext);

    @Nullable
    QueryPageResult listNodeContentLocationMessageId(String str, Code code, long j, FetchType fetchType, int i, int i2, String str2, CallContext callContext);

    @Nullable
    String refresh(CallContext callContext, boolean z);
}
