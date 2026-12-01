package com.google.firebase.messaging;

import com.google.firebase.encoders.proto.AtProtobuf;
import com.google.firebase.encoders.proto.Protobuf;
import com.google.firebase.messaging.reporting.MessagingClientEvent;
import com.google.firebase.messaging.reporting.MessagingClientEventExtension;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.taobao.message.common.constant.EventConstants;
import java.io.IOException;
import java.util.HashMap;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
public final class AutoProtoEncoderDoNotUseEncoder implements qk1.a {
    public static final int CODEGEN_VERSION = 2;
    public static final qk1.a CONFIG = new AutoProtoEncoderDoNotUseEncoder();

    public static final class MessagingClientEventEncoder implements pk1.c<MessagingClientEvent> {
        private static final pk1.b ANALYTICSLABEL_DESCRIPTOR;
        private static final pk1.b BULKID_DESCRIPTOR;
        private static final pk1.b CAMPAIGNID_DESCRIPTOR;
        private static final pk1.b COLLAPSEKEY_DESCRIPTOR;
        private static final pk1.b COMPOSERLABEL_DESCRIPTOR;
        private static final pk1.b EVENT_DESCRIPTOR;
        static final MessagingClientEventEncoder INSTANCE = new MessagingClientEventEncoder();
        private static final pk1.b INSTANCEID_DESCRIPTOR;
        private static final pk1.b MESSAGEID_DESCRIPTOR;
        private static final pk1.b MESSAGETYPE_DESCRIPTOR;
        private static final pk1.b PACKAGENAME_DESCRIPTOR;
        private static final pk1.b PRIORITY_DESCRIPTOR;
        private static final pk1.b PROJECTNUMBER_DESCRIPTOR;
        private static final pk1.b SDKPLATFORM_DESCRIPTOR;
        private static final pk1.b TOPIC_DESCRIPTOR;
        private static final pk1.b TTL_DESCRIPTOR;

        static {
            AtProtobuf atProtobufB = AtProtobuf.b();
            atProtobufB.a = 1;
            Protobuf protobufA = atProtobufB.a();
            HashMap map = new HashMap();
            map.put(protobufA.annotationType(), protobufA);
            PROJECTNUMBER_DESCRIPTOR = new pk1.b("projectNumber", com.aliexpress.android.aehome.page.f.c(map));
            AtProtobuf atProtobufB2 = AtProtobuf.b();
            atProtobufB2.a = 2;
            Protobuf protobufA2 = atProtobufB2.a();
            HashMap map2 = new HashMap();
            map2.put(protobufA2.annotationType(), protobufA2);
            MESSAGEID_DESCRIPTOR = new pk1.b(EventConstants.EVENT_KEY_MESSAGE_CODE, com.aliexpress.android.aehome.page.f.c(map2));
            AtProtobuf atProtobufB3 = AtProtobuf.b();
            atProtobufB3.a = 3;
            Protobuf protobufA3 = atProtobufB3.a();
            HashMap map3 = new HashMap();
            map3.put(protobufA3.annotationType(), protobufA3);
            INSTANCEID_DESCRIPTOR = new pk1.b("instanceId", com.aliexpress.android.aehome.page.f.c(map3));
            AtProtobuf atProtobufB4 = AtProtobuf.b();
            atProtobufB4.a = 4;
            Protobuf protobufA4 = atProtobufB4.a();
            HashMap map4 = new HashMap();
            map4.put(protobufA4.annotationType(), protobufA4);
            MESSAGETYPE_DESCRIPTOR = new pk1.b("messageType", com.aliexpress.android.aehome.page.f.c(map4));
            AtProtobuf atProtobufB5 = AtProtobuf.b();
            atProtobufB5.a = 5;
            Protobuf protobufA5 = atProtobufB5.a();
            HashMap map5 = new HashMap();
            map5.put(protobufA5.annotationType(), protobufA5);
            SDKPLATFORM_DESCRIPTOR = new pk1.b("sdkPlatform", com.aliexpress.android.aehome.page.f.c(map5));
            AtProtobuf atProtobufB6 = AtProtobuf.b();
            atProtobufB6.a = 6;
            Protobuf protobufA6 = atProtobufB6.a();
            HashMap map6 = new HashMap();
            map6.put(protobufA6.annotationType(), protobufA6);
            PACKAGENAME_DESCRIPTOR = new pk1.b("packageName", com.aliexpress.android.aehome.page.f.c(map6));
            AtProtobuf atProtobufB7 = AtProtobuf.b();
            atProtobufB7.a = 7;
            Protobuf protobufA7 = atProtobufB7.a();
            HashMap map7 = new HashMap();
            map7.put(protobufA7.annotationType(), protobufA7);
            COLLAPSEKEY_DESCRIPTOR = new pk1.b(RemoteMessageConst.COLLAPSE_KEY, com.aliexpress.android.aehome.page.f.c(map7));
            AtProtobuf atProtobufB8 = AtProtobuf.b();
            atProtobufB8.a = 8;
            Protobuf protobufA8 = atProtobufB8.a();
            HashMap map8 = new HashMap();
            map8.put(protobufA8.annotationType(), protobufA8);
            PRIORITY_DESCRIPTOR = new pk1.b(RemoteMessageConst.Notification.PRIORITY, com.aliexpress.android.aehome.page.f.c(map8));
            AtProtobuf atProtobufB9 = AtProtobuf.b();
            atProtobufB9.a = 9;
            Protobuf protobufA9 = atProtobufB9.a();
            HashMap map9 = new HashMap();
            map9.put(protobufA9.annotationType(), protobufA9);
            TTL_DESCRIPTOR = new pk1.b(RemoteMessageConst.TTL, com.aliexpress.android.aehome.page.f.c(map9));
            AtProtobuf atProtobufB10 = AtProtobuf.b();
            atProtobufB10.a = 10;
            Protobuf protobufA10 = atProtobufB10.a();
            HashMap map10 = new HashMap();
            map10.put(protobufA10.annotationType(), protobufA10);
            TOPIC_DESCRIPTOR = new pk1.b("topic", com.aliexpress.android.aehome.page.f.c(map10));
            AtProtobuf atProtobufB11 = AtProtobuf.b();
            atProtobufB11.a = 11;
            Protobuf protobufA11 = atProtobufB11.a();
            HashMap map11 = new HashMap();
            map11.put(protobufA11.annotationType(), protobufA11);
            BULKID_DESCRIPTOR = new pk1.b("bulkId", com.aliexpress.android.aehome.page.f.c(map11));
            AtProtobuf atProtobufB12 = AtProtobuf.b();
            atProtobufB12.a = 12;
            Protobuf protobufA12 = atProtobufB12.a();
            HashMap map12 = new HashMap();
            map12.put(protobufA12.annotationType(), protobufA12);
            EVENT_DESCRIPTOR = new pk1.b("event", com.aliexpress.android.aehome.page.f.c(map12));
            AtProtobuf atProtobufB13 = AtProtobuf.b();
            atProtobufB13.a = 13;
            Protobuf protobufA13 = atProtobufB13.a();
            HashMap map13 = new HashMap();
            map13.put(protobufA13.annotationType(), protobufA13);
            ANALYTICSLABEL_DESCRIPTOR = new pk1.b("analyticsLabel", com.aliexpress.android.aehome.page.f.c(map13));
            AtProtobuf atProtobufB14 = AtProtobuf.b();
            atProtobufB14.a = 14;
            Protobuf protobufA14 = atProtobufB14.a();
            HashMap map14 = new HashMap();
            map14.put(protobufA14.annotationType(), protobufA14);
            CAMPAIGNID_DESCRIPTOR = new pk1.b("campaignId", com.aliexpress.android.aehome.page.f.c(map14));
            AtProtobuf atProtobufB15 = AtProtobuf.b();
            atProtobufB15.a = 15;
            Protobuf protobufA15 = atProtobufB15.a();
            HashMap map15 = new HashMap();
            map15.put(protobufA15.annotationType(), protobufA15);
            COMPOSERLABEL_DESCRIPTOR = new pk1.b("composerLabel", com.aliexpress.android.aehome.page.f.c(map15));
        }

        private MessagingClientEventEncoder() {
        }

        @Override // pk1.a
        public void encode(MessagingClientEvent messagingClientEvent, pk1.d dVar) throws IOException {
            dVar.d(PROJECTNUMBER_DESCRIPTOR, messagingClientEvent.getProjectNumber());
            dVar.b(MESSAGEID_DESCRIPTOR, messagingClientEvent.getMessageId());
            dVar.b(INSTANCEID_DESCRIPTOR, messagingClientEvent.getInstanceId());
            dVar.b(MESSAGETYPE_DESCRIPTOR, messagingClientEvent.getMessageType());
            dVar.b(SDKPLATFORM_DESCRIPTOR, messagingClientEvent.getSdkPlatform());
            dVar.b(PACKAGENAME_DESCRIPTOR, messagingClientEvent.getPackageName());
            dVar.b(COLLAPSEKEY_DESCRIPTOR, messagingClientEvent.getCollapseKey());
            dVar.c(PRIORITY_DESCRIPTOR, messagingClientEvent.getPriority());
            dVar.c(TTL_DESCRIPTOR, messagingClientEvent.getTtl());
            dVar.b(TOPIC_DESCRIPTOR, messagingClientEvent.getTopic());
            dVar.d(BULKID_DESCRIPTOR, messagingClientEvent.getBulkId());
            dVar.b(EVENT_DESCRIPTOR, messagingClientEvent.getEvent());
            dVar.b(ANALYTICSLABEL_DESCRIPTOR, messagingClientEvent.getAnalyticsLabel());
            dVar.d(CAMPAIGNID_DESCRIPTOR, messagingClientEvent.getCampaignId());
            dVar.b(COMPOSERLABEL_DESCRIPTOR, messagingClientEvent.getComposerLabel());
        }
    }

    public static final class MessagingClientEventExtensionEncoder implements pk1.c<MessagingClientEventExtension> {
        static final MessagingClientEventExtensionEncoder INSTANCE = new MessagingClientEventExtensionEncoder();
        private static final pk1.b MESSAGINGCLIENTEVENT_DESCRIPTOR;

        static {
            AtProtobuf atProtobufB = AtProtobuf.b();
            atProtobufB.a = 1;
            Protobuf protobufA = atProtobufB.a();
            HashMap map = new HashMap();
            map.put(protobufA.annotationType(), protobufA);
            MESSAGINGCLIENTEVENT_DESCRIPTOR = new pk1.b("messagingClientEvent", com.aliexpress.android.aehome.page.f.c(map));
        }

        private MessagingClientEventExtensionEncoder() {
        }

        @Override // pk1.a
        public void encode(MessagingClientEventExtension messagingClientEventExtension, pk1.d dVar) throws IOException {
            dVar.b(MESSAGINGCLIENTEVENT_DESCRIPTOR, messagingClientEventExtension.getMessagingClientEventInternal());
        }
    }

    public static final class ProtoEncoderDoNotUseEncoder implements pk1.c<ProtoEncoderDoNotUse> {
        static final ProtoEncoderDoNotUseEncoder INSTANCE = new ProtoEncoderDoNotUseEncoder();
        private static final pk1.b MESSAGINGCLIENTEVENTEXTENSION_DESCRIPTOR = pk1.b.a("messagingClientEventExtension");

        private ProtoEncoderDoNotUseEncoder() {
        }

        @Override // pk1.a
        public void encode(ProtoEncoderDoNotUse protoEncoderDoNotUse, pk1.d dVar) throws IOException {
            dVar.b(MESSAGINGCLIENTEVENTEXTENSION_DESCRIPTOR, protoEncoderDoNotUse.getMessagingClientEventExtension());
        }
    }

    private AutoProtoEncoderDoNotUseEncoder() {
    }

    @Override // qk1.a
    public void configure(qk1.b<?> bVar) {
        bVar.a(ProtoEncoderDoNotUse.class, ProtoEncoderDoNotUseEncoder.INSTANCE);
        bVar.a(MessagingClientEventExtension.class, MessagingClientEventExtensionEncoder.INSTANCE);
        bVar.a(MessagingClientEvent.class, MessagingClientEventEncoder.INSTANCE);
    }
}
