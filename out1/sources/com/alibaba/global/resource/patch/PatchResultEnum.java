package com.alibaba.global.resource.patch;

import com.alibaba.global.verifysdk.widget.CodeInputView;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u000e"}, d2 = {"Lcom/alibaba/global/resource/patch/PatchResultEnum;", CodeInputView.EMPTY_TEXT, "content", CodeInputView.EMPTY_TEXT, "(Ljava/lang/String;ILjava/lang/String;)V", "getContent", "()Ljava/lang/String;", "setContent", "(Ljava/lang/String;)V", "RESULT_FAILURE_LOAD_THROWABLE", "RESULT_SUCCESS", "RESULT_FAILURE_RESOURCE_FILE_PATH_EMPTY", "RESULT_FAILURE_RESOURCE_FILE_NOT_EXIST", "RESULT_FAILURE_CONTEXT_NULL", "resource-hotpatch_release"}, k = 1, mv = {1, 1, 15})
public enum PatchResultEnum {
    RESULT_FAILURE_LOAD_THROWABLE("资源加载异常"),
    RESULT_SUCCESS("资源加载成功"),
    RESULT_FAILURE_RESOURCE_FILE_PATH_EMPTY("资源文件路径为空"),
    RESULT_FAILURE_RESOURCE_FILE_NOT_EXIST("资源文件不存在"),
    RESULT_FAILURE_CONTEXT_NULL("context为空");


    @NotNull
    private String content;

    PatchResultEnum(String str) {
        this.content = str;
    }

    @NotNull
    public final String getContent() {
        return this.content;
    }

    public final void setContent(@NotNull String str) {
        i.g(str, "<set-?>");
        this.content = str;
    }
}
