package com.taobao.message.ripple.segment.helper;

import androidx.annotation.Nullable;
import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import com.lazada.msg.ui.component.translationpanel.i;
import com.taobao.message.common.code.SessionCodeConverter;
import com.taobao.message.common.inter.service.model.CallContext;
import com.taobao.message.common.inter.service.type.FetchType;
import com.taobao.message.kit.util.MessageLog;
import com.taobao.message.orm_common.model.MixInboxModel;
import com.taobao.message.ripple.datasource.dataobject.Message;
import com.taobao.message.ripple.datasource.dataobject.MessageQueryResult;
import com.taobao.message.ripple.db.dao.MixInboxDaoWrapper;
import com.taobao.message.ripple.segment.MixInbox;
import com.taobao.message.ripple.segment.Segment;
import com.taobao.message.ripple.segment.SegmentTypeConstant;
import com.taobao.message.ripple.utils.MixInboxUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class MixInboxHelper {
    private static transient /* synthetic */ ISurgeon $surgeonFlag = null;
    private static final boolean LOG_SWITCH = true;
    private static final String MIXINBOX_VERSION = "0";
    public static final int MODE_ADD = 0;
    public static final int MODE_APPEND = 2;
    public static final int MODE_NONE = 3;
    public static final int MODE_REPLACE = 1;
    private static final String TAG = "MixInboxHelper";
    private String mIdentifier;
    private MixInboxDaoWrapper mixInboxDaoWrapper;

    public MixInboxHelper(String str) {
        this.mIdentifier = str;
        this.mixInboxDaoWrapper = new MixInboxDaoWrapper(str);
    }

    private MixInbox findIfNotCreateMixInbox(String str, CallContext callContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "339585749")) {
            return (MixInbox) iSurgeon.surgeon$dispatch("339585749", new Object[]{this, str, callContext});
        }
        MixInbox mixInbox = getMixInbox(str, callContext);
        if (mixInbox == null) {
            return MixInbox.create("0", str);
        }
        return !"0".equals(mixInbox.getVersion()) ? MixInbox.create("0", str) : mixInbox;
    }

    @Nullable
    private MixInbox getMixInbox(String str, CallContext callContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "186858232")) {
            return (MixInbox) iSurgeon.surgeon$dispatch("186858232", new Object[]{this, str, callContext});
        }
        MixInboxModel mixInboxModel = new MixInboxModel();
        mixInboxModel.setKey(str);
        List<MixInbox> listListParseMixInboxModelToMixInboxDo = MixInboxUtils.listParseMixInboxModelToMixInboxDo(this.mixInboxDaoWrapper.query(mixInboxModel, -1, null, callContext));
        if (listListParseMixInboxModelToMixInboxDo == null || listListParseMixInboxModelToMixInboxDo.size() <= 0) {
            return null;
        }
        return listListParseMixInboxModelToMixInboxDo.get(0);
    }

    private boolean saveMixInbox(List<MixInbox> list, CallContext callContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "92612859") ? ((Boolean) iSurgeon.surgeon$dispatch("92612859", new Object[]{this, list, callContext})).booleanValue() : this.mixInboxDaoWrapper.replaceBatch(MixInboxUtils.listParseMixInboxDoToMixInboxModel(list), callContext);
    }

    private MessageQueryResult selectMessageInSegment(List<Message> list, @Nullable Segment segment) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1839120974")) {
            return (MessageQueryResult) iSurgeon.surgeon$dispatch("-1839120974", new Object[]{this, list, segment});
        }
        ArrayList arrayList = new ArrayList();
        if (list != null) {
            for (Message message : list) {
                if (message.getGenerateFromLocal()) {
                    arrayList.add(message);
                } else if (segment != null && segment.contains(SessionCodeConverter.getSessionId(message.getSessionCode()), message.getSendTime())) {
                    arrayList.add(message);
                }
            }
        }
        MessageQueryResult messageQueryResult = new MessageQueryResult();
        messageQueryResult.setMessages(arrayList);
        if (segment == null) {
            messageQueryResult.setSegmentStartTime(-1L);
            messageQueryResult.setSegmentEndTime(-1L);
            return messageQueryResult;
        }
        messageQueryResult.setSegmentStartTime(segment.getStartTime());
        messageQueryResult.setSegmentEndTime(segment.getEndTime());
        return messageQueryResult;
    }

    private Map<String, List<Message>> splitBySessionId(List<Message> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "98289873")) {
            return (Map) iSurgeon.surgeon$dispatch("98289873", new Object[]{this, list});
        }
        HashMap map = new HashMap();
        for (Message message : list) {
            String sessionId = SessionCodeConverter.getSessionId(message.getSessionCode());
            List arrayList = (List) map.get(sessionId);
            if (arrayList == null) {
                arrayList = new ArrayList();
                map.put(sessionId, arrayList);
            }
            arrayList.add(message);
        }
        return map;
    }

    private boolean tryAddSegment(String str, MixInbox mixInbox, int i, Segment segment, int i2) {
        StringBuilder sb;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-1912351845")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("-1912351845", new Object[]{this, str, mixInbox, Integer.valueOf(i), segment, Integer.valueOf(i2)})).booleanValue();
        }
        String jSONString = mixInbox.toJSONString();
        if (segment == null) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(mixInbox.hashCode());
            sb2.append("|");
            sb2.append(i);
            sb2.append("|");
            i.b(sb2, segment != null ? segment.toString() : "Segment null", "|", jSONString, "|");
            sb2.append(mixInbox.toJSONString());
            MessageLog.d(TAG, sb2.toString());
            return false;
        }
        try {
            if (!mixInbox.isContainSegment(i, segment)) {
                if (i2 == 0) {
                    mixInbox.addSegment(i, segment);
                    sb = new StringBuilder();
                    sb.append(mixInbox.hashCode());
                    sb.append("|");
                    sb.append(i);
                    sb.append("|");
                } else if (i2 == 2) {
                    mixInbox.appendSegment(i, segment);
                    sb = new StringBuilder();
                    sb.append(mixInbox.hashCode());
                    sb.append("|");
                    sb.append(i);
                    sb.append("|");
                } else if (i2 == 1) {
                    mixInbox.replaceSegment(i, segment);
                    sb = new StringBuilder();
                    sb.append(mixInbox.hashCode());
                    sb.append("|");
                    sb.append(i);
                    sb.append("|");
                }
                sb.append(segment.toString());
                sb.append("|");
                sb.append(jSONString);
                sb.append("|");
                sb.append(mixInbox.toJSONString());
                MessageLog.d(TAG, sb.toString());
                return true;
            }
            MessageLog.d(TAG, mixInbox.hashCode() + "|" + i + "|" + segment.toString() + "|" + jSONString + "|" + mixInbox.toJSONString());
            return false;
        } catch (Throwable th) {
            MessageLog.d(TAG, mixInbox.hashCode() + "|" + i + "|" + segment.toString() + "|" + jSONString + "|" + mixInbox.toJSONString());
            throw th;
        }
    }

    @Nullable
    public Segment createMessageSegment(List<Message> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "-2122440622")) {
            return (Segment) iSurgeon.surgeon$dispatch("-2122440622", new Object[]{this, list});
        }
        if (list != null && !list.isEmpty()) {
            Segment segment = new Segment();
            long sendTime = Long.MAX_VALUE;
            long sendTime2 = Long.MIN_VALUE;
            for (Message message : list) {
                if (message.getSendTime() <= 0) {
                    return null;
                }
                if (message.getSendTime() < sendTime) {
                    sendTime = message.getSendTime();
                }
                if (message.getSendTime() > sendTime2) {
                    sendTime2 = message.getSendTime();
                }
                segment.addId(SessionCodeConverter.getSessionId(message.getSessionCode()));
            }
            if (sendTime <= sendTime2 && segment.getIdSet() != null && !segment.getIdSet().isEmpty()) {
                segment.setStartTime(sendTime);
                segment.setEndTime(sendTime2);
                return segment;
            }
        }
        return null;
    }

    public void deleteAll(CallContext callContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "839275203")) {
            iSurgeon.surgeon$dispatch("839275203", new Object[]{this, callContext});
        } else {
            this.mixInboxDaoWrapper.deleteAll(callContext);
        }
    }

    public boolean deleteBySessionId(List<String> list) {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-506478011") ? ((Boolean) iSurgeon.surgeon$dispatch("-506478011", new Object[]{this, list})).booleanValue() : this.mixInboxDaoWrapper.deleteBySessionId(list);
    }

    public boolean saveMessageSegment(List<Message> list, int i, CallContext callContext) {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "1020148672")) {
            return ((Boolean) iSurgeon.surgeon$dispatch("1020148672", new Object[]{this, list, Integer.valueOf(i), callContext})).booleanValue();
        }
        for (Message message : list) {
            MessageLog.d(TAG, message.getMessageCode() + "|" + message.getSendTime());
        }
        ArrayList arrayList = new ArrayList();
        Map<String, List<Message>> mapSplitBySessionId = splitBySessionId(list);
        Segment segmentCreateMessageSegment = createMessageSegment(list);
        for (Map.Entry<String, List<Message>> entry : mapSplitBySessionId.entrySet()) {
            MixInbox mixInboxFindIfNotCreateMixInbox = findIfNotCreateMixInbox(entry.getKey(), callContext);
            if (mixInboxFindIfNotCreateMixInbox == null) {
                throw new RuntimeException("MixInbox drop!");
            }
            int i2 = i;
            if (tryAddSegment(entry.getKey(), mixInboxFindIfNotCreateMixInbox, SegmentTypeConstant.TYPE_MESSAGE, segmentCreateMessageSegment, i2)) {
                arrayList.add(mixInboxFindIfNotCreateMixInbox);
            }
            i = i2;
        }
        if (arrayList.size() > 0) {
            return saveMixInbox(arrayList, callContext);
        }
        return true;
    }

    @Nullable
    public MessageQueryResult selectMessageInSegment(String str, long j, List<Message> list, CallContext callContext) {
        Segment segmentFindSegment;
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "160241086")) {
            return (MessageQueryResult) iSurgeon.surgeon$dispatch("160241086", new Object[]{this, str, Long.valueOf(j), list, callContext});
        }
        if (str == null) {
            return null;
        }
        MixInbox mixInbox = getMixInbox(str, callContext);
        if (mixInbox != null) {
            if (j < 0) {
                segmentFindSegment = mixInbox.findSegment(SegmentTypeConstant.TYPE_MESSAGE, FetchType.FetchTypeNew);
            } else {
                segmentFindSegment = mixInbox.findSegment(SegmentTypeConstant.TYPE_MESSAGE, j);
            }
            if (segmentFindSegment != null) {
                return selectMessageInSegment(list, segmentFindSegment);
            }
        }
        return selectMessageInSegment(list, null);
    }
}
