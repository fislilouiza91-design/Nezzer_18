package com.aliexpress.component.ship.pojo;

import java.io.Serializable;
import java.util.List;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes2.dex */
public class FreightView implements Serializable {
    public List<FreightService> availableFreightServices;
    public boolean displayable;
    public String freightMsg;
    public FreightService recommededService;
}
