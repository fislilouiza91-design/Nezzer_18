package com.aliexpress.module.navigation.service.pojo;

import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes3.dex */
public class DispatcherResult {
    public List<DispatcherRule> dispatcherRules;

    public static class DispatcherRule {
        public String alias;
        public HashMap<String, String> fixedParamRule;
        public String matchType;
        public String priority;
        public HashMap<String, String> regexpParamRule;
        public String url;
        public HashMap<String, String> urlParamRule;
    }
}
