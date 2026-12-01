package com.alibaba.aliexpresshd.receiver;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.BatteryManager;
import android.os.PowerManager;
import android.text.TextUtils;
import bh.b;
import com.ahe.android.hybridengine.widget.AHEScrollableLayout;
import com.alibaba.aliexpresshd.notification.headsup.scene.ScenesEvent;
import com.alibaba.aliexpresshd.notification.headsup.scene.c;
import com.alibaba.aliexpresshd.util.sensitivity.DeviceInfoCollector;
import com.alibaba.fastjson.parser.JSONToken;
import com.alibaba.global.verifysdk.widget.CodeInputView;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import d61.e;
import dh.k;
import java.util.HashMap;
import sf.a;
import xg.g;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class SystemBroadcastReceiver extends BroadcastReceiver {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f8828a = 0;

    public final void a(HashMap<String, String> map) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "691586497")) {
            iSurgeon.surgeon$dispatch("691586497", new Object[]{this, map});
            return;
        }
        if (!k.r()) {
            a.a("push_flow_system broadcast", "trackEvent: disable report user event");
            return;
        }
        a.a("push_flow_system broadcast", "trackEvent: " + map);
        e.b().b(new b(map, 0));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:13:0x005e  */
    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        byte b10 = 2;
        int i10 = 0;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1270516640")) {
            iSurgeon.surgeon$dispatch("-1270516640", new Object[]{this, context, intent});
        }
        if (intent == null) {
            return;
        }
        String action = intent.getAction();
        if (TextUtils.isEmpty(action)) {
            return;
        }
        ph.e.j("push_flow_system broadcast", android.taobao.windvane.embed.a.c("receive action: ", action));
        HashMap<String, String> map = new HashMap<>();
        action.getClass();
        switch (action.hashCode()) {
            case -2128145023:
                if (!action.equals("android.intent.action.SCREEN_OFF")) {
                    b10 = -1;
                } else {
                    b10 = 0;
                }
                break;
            case -1980154005:
                if (!action.equals("android.intent.action.BATTERY_OKAY")) {
                    b10 = -1;
                } else {
                    b10 = 1;
                }
                break;
            case -1886648615:
                if (!action.equals("android.intent.action.ACTION_POWER_DISCONNECTED")) {
                    b10 = -1;
                }
                break;
            case -1676458352:
                if (!action.equals("android.intent.action.HEADSET_PLUG")) {
                    b10 = -1;
                } else {
                    b10 = 3;
                }
                break;
            case -1454123155:
                if (!action.equals("android.intent.action.SCREEN_ON")) {
                    b10 = -1;
                } else {
                    b10 = 4;
                }
                break;
            case -1076576821:
                if (!action.equals("android.intent.action.AIRPLANE_MODE")) {
                    b10 = -1;
                } else {
                    b10 = 5;
                }
                break;
            case -873536848:
                if (!action.equals("android.intent.action.INPUT_METHOD_CHANGED")) {
                    b10 = -1;
                } else {
                    b10 = 6;
                }
                break;
            case -286614297:
                if (!action.equals("android.intent.action.CAMERA_BUTTON")) {
                    b10 = -1;
                } else {
                    b10 = 7;
                }
                break;
            case 490310653:
                if (!action.equals("android.intent.action.BATTERY_LOW")) {
                    b10 = -1;
                } else {
                    b10 = 8;
                }
                break;
            case 798292259:
                if (!action.equals("android.intent.action.BOOT_COMPLETED")) {
                    b10 = -1;
                } else {
                    b10 = 9;
                }
                break;
            case 823795052:
                if (!action.equals("android.intent.action.USER_PRESENT")) {
                    b10 = -1;
                } else {
                    b10 = 10;
                }
                break;
            case 1019184907:
                if (!action.equals("android.intent.action.ACTION_POWER_CONNECTED")) {
                    b10 = -1;
                } else {
                    b10 = 11;
                }
                break;
            case 1566545774:
                if (!action.equals("android.intent.action.ASSIST")) {
                    b10 = -1;
                } else {
                    b10 = 12;
                }
                break;
            case 1779291251:
                if (!action.equals("android.os.action.POWER_SAVE_MODE_CHANGED")) {
                    b10 = -1;
                } else {
                    b10 = 13;
                }
                break;
            case 1947666138:
                if (!action.equals("android.intent.action.ACTION_SHUTDOWN")) {
                    b10 = -1;
                } else {
                    b10 = 14;
                }
                break;
            default:
                b10 = -1;
                break;
        }
        switch (b10) {
            case 0:
                if (g.o()) {
                    g.g(context);
                }
                map.put("action", "ACTION_SCREEN_OFF");
                a(map);
                break;
            case 1:
                map.put("action", "ACTION_BATTERY_OKAY");
                a(map);
                break;
            case 2:
                map.put("action", "ACTION_POWER_DISCONNECTED");
                map.put("level", intent.getIntExtra("level", -1) + CodeInputView.EMPTY_TEXT);
                map.put(AHEScrollableLayout.MSG_PROPERTY_status, intent.getIntExtra(AHEScrollableLayout.MSG_PROPERTY_status, 1) + CodeInputView.EMPTY_TEXT);
                a(map);
                break;
            case 3:
                int intExtra = intent.getIntExtra("state", -1);
                map.put("action", "ACTION_HEADSET_PLUG");
                map.put("state", intExtra + CodeInputView.EMPTY_TEXT);
                a(map);
                break;
            case 4:
                map.put("action", "ACTION_SCREEN_ON");
                a(map);
                break;
            case 5:
                if (intent.getBooleanExtra("state", false)) {
                    map.put("action", "ACTION_AIRPLANE_MODE_OPEN");
                } else {
                    map.put("action", "ACTION_AIRPLANE_MODE_CLOSE");
                }
                a(map);
                break;
            case 6:
                map.put("action", "ACTION_INPUT_METHOD_CHANGED");
                a(map);
                break;
            case 7:
                map.put("action", "ACTION_CAMERA_BUTTON");
                a(map);
                break;
            case 8:
                map.put("action", "ACTION_BATTERY_LOW");
                a(map);
                break;
            case 9:
                map.put("action", "ACTION_BOOT_COMPLETED");
                a(map);
                break;
            case 10:
                c.b().c(new ScenesEvent(ScenesEvent.TYPE.DEVICE_UN_LOCK));
                e.b().b(new bh.a(context, i10));
                map.put("action", "ACTION_USER_PRESENT");
                a(map);
                break;
            case 11:
                map.put("action", "ACTION_POWER_CONNECTED");
                map.put("level", intent.getIntExtra("level", -1) + CodeInputView.EMPTY_TEXT);
                map.put(AHEScrollableLayout.MSG_PROPERTY_status, intent.getIntExtra(AHEScrollableLayout.MSG_PROPERTY_status, 1) + CodeInputView.EMPTY_TEXT);
                a(map);
                break;
            case 12:
                map.put("action", "ACTION_ASSIST");
                a(map);
                break;
            case JSONToken.RBRACE /* 13 */:
                boolean zIsPowerSaveMode = ((PowerManager) context.getSystemService("power")).isPowerSaveMode();
                map.put("action", "ACTION_POWER_SAVE_MODE_CHANGED");
                map.put("isPowerSaveMode", zIsPowerSaveMode + CodeInputView.EMPTY_TEXT);
                int intProperty = ((BatteryManager) context.getSystemService("batterymanager")).getIntProperty(4);
                map.put("battery", intProperty + CodeInputView.EMPTY_TEXT);
                a(map);
                if (zIsPowerSaveMode) {
                    DeviceInfoCollector.d().c(context, Integer.valueOf(intProperty));
                }
                break;
            case JSONToken.LBRACKET /* 14 */:
                map.put("action", "ACTION_SHUTDOWN");
                a(map);
                break;
        }
    }
}
