package com.lazada.msg.ui.component.messageflow.message.interactioncard;

import android.text.TextUtils;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import gn1.i;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public class InteractionContent implements i, Serializable {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    public String actionSize;
    public String buyerUserId;
    public List<InteractionItem> interactionList = new ArrayList();
    public String sellerId;
    public String sellerMasterUserId;
    public String txt;

    private List<InteractionItem> getTextItem() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1709624818")) {
            return (List) iSurgeon.surgeon$dispatch("-1709624818", new Object[]{this});
        }
        ArrayList arrayList = new ArrayList();
        InteractionItem interactionItem = new InteractionItem();
        interactionItem.setActionTxt("Follow our store to join the game");
        interactionItem.setActionCode("action1Code1");
        arrayList.add(interactionItem);
        InteractionItem interactionItem2 = new InteractionItem();
        interactionItem2.setActionTxt("Have questions?Q&A link");
        interactionItem2.setActionCode("action1Code2");
        arrayList.add(interactionItem2);
        InteractionItem interactionItem3 = new InteractionItem();
        interactionItem3.setActionTxt("Hyperlink");
        interactionItem3.setActionCode("action1Code2");
        arrayList.add(interactionItem3);
        return arrayList;
    }

    /* JADX INFO: renamed from: fromMap, reason: collision with other method in class */
    public /* bridge */ /* synthetic */ i m72fromMap(Map map) {
        return fromMap((Map<String, Object>) map);
    }

    public HashMap<String, Object> toMap(HashMap<String, Object> map) {
        int i = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1950796776")) {
            return (HashMap) iSurgeon.surgeon$dispatch("1950796776", new Object[]{this, map});
        }
        if (map == null) {
            map = new HashMap<>();
        }
        map.put("sellerId", this.sellerId);
        map.put("txt", this.txt);
        map.put("sellerMasterUserId", this.sellerMasterUserId);
        map.put("buyerUserId", this.buyerUserId);
        map.put("actionSize", this.actionSize);
        List<InteractionItem> list = this.interactionList;
        if (list != null && list.size() > 0) {
            while (i < this.interactionList.size()) {
                StringBuilder sb = new StringBuilder("action");
                int i2 = i + 1;
                sb.append(i2);
                sb.append("Txt");
                map.put(sb.toString(), this.interactionList.get(i).getActionTxt());
                map.put("action" + i2 + "Code", this.interactionList.get(i).getActionCode());
                i = i2;
            }
        }
        return map;
    }

    public InteractionContent fromMap(Map<String, Object> map) {
        int i = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "663048720")) {
            return (InteractionContent) iSurgeon.surgeon$dispatch("663048720", new Object[]{this, map});
        }
        if (map == null) {
            return null;
        }
        this.sellerId = (String) map.get("sellerId");
        this.txt = (String) map.get("txt");
        this.sellerMasterUserId = (String) map.get("sellerMasterUserId");
        this.buyerUserId = (String) map.get("buyerUserId");
        String str = (String) map.get("actionSize");
        this.actionSize = str;
        if (!TextUtils.isEmpty(str)) {
            int i2 = 10;
            try {
                int i3 = Integer.parseInt(this.actionSize);
                i2 = i3 >= 0 ? i3 : 10;
            } catch (Exception unused) {
            } finally {
                this.interactionList = new ArrayList();
                while (i < 10) {
                    StringBuilder sb = new StringBuilder("action");
                    i++;
                    sb.append(i);
                    sb.append("Txt");
                    String str2 = (String) map.get(sb.toString());
                    String str3 = (String) map.get("action" + i + "Code");
                    InteractionItem interactionItem = new InteractionItem();
                    interactionItem.setActionCode(str3);
                    interactionItem.setActionTxt(str2);
                    this.interactionList.add(interactionItem);
                }
            }
        }
        return this;
    }
}
