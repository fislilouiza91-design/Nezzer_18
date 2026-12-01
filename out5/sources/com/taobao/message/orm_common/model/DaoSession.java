package com.taobao.message.orm_common.model;

import com.alibaba.surgeon.bridge.ISurgeon;
import com.alibaba.surgeon.instrument.InstrumentAPI;
import java.util.Map;
import mz1.a;
import org.greenrobot.greendao.c;
import org.greenrobot.greendao.identityscope.IdentityScopeType;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class DaoSession extends c {
    private static transient /* synthetic */ ISurgeon $surgeonFlag;
    private final AccountModelDao accountModelDao;
    private final a accountModelDaoConfig;
    private final ConfigModelDao configModelDao;
    private final a configModelDaoConfig;
    private final FolderModelDao folderModelDao;
    private final a folderModelDaoConfig;
    private final MessageModelDao messageModelDao;
    private final a messageModelDaoConfig;
    private final MixInboxModelDao mixInboxModelDao;
    private final a mixInboxModelDaoConfig;
    private final NodeModelDao nodeModelDao;
    private final a nodeModelDaoConfig;
    private final OfficialMessageModelDao officialMessageModelDao;
    private final a officialMessageModelDaoConfig;
    private final OfficialTabModelDao officialTabModelDao;
    private final a officialTabModelDaoConfig;
    private final SessionModelDao sessionModelDao;
    private final a sessionModelDaoConfig;

    public DaoSession(kz1.a aVar, IdentityScopeType identityScopeType, Map<Class<? extends org.greenrobot.greendao.a<?, ?>>, a> map) {
        super(aVar);
        a aVar2 = map.get(AccountModelDao.class);
        aVar2.getClass();
        a aVar3 = new a(aVar2);
        this.accountModelDaoConfig = aVar3;
        aVar3.b(identityScopeType);
        a aVar4 = map.get(ConfigModelDao.class);
        aVar4.getClass();
        a aVar5 = new a(aVar4);
        this.configModelDaoConfig = aVar5;
        aVar5.b(identityScopeType);
        a aVar6 = map.get(FolderModelDao.class);
        aVar6.getClass();
        a aVar7 = new a(aVar6);
        this.folderModelDaoConfig = aVar7;
        aVar7.b(identityScopeType);
        a aVar8 = map.get(MessageModelDao.class);
        aVar8.getClass();
        a aVar9 = new a(aVar8);
        this.messageModelDaoConfig = aVar9;
        aVar9.b(identityScopeType);
        a aVar10 = map.get(MixInboxModelDao.class);
        aVar10.getClass();
        a aVar11 = new a(aVar10);
        this.mixInboxModelDaoConfig = aVar11;
        aVar11.b(identityScopeType);
        a aVar12 = map.get(NodeModelDao.class);
        aVar12.getClass();
        a aVar13 = new a(aVar12);
        this.nodeModelDaoConfig = aVar13;
        aVar13.b(identityScopeType);
        a aVar14 = map.get(OfficialMessageModelDao.class);
        aVar14.getClass();
        a aVar15 = new a(aVar14);
        this.officialMessageModelDaoConfig = aVar15;
        aVar15.b(identityScopeType);
        a aVar16 = map.get(OfficialTabModelDao.class);
        aVar16.getClass();
        a aVar17 = new a(aVar16);
        this.officialTabModelDaoConfig = aVar17;
        aVar17.b(identityScopeType);
        a aVar18 = map.get(SessionModelDao.class);
        aVar18.getClass();
        a aVar19 = new a(aVar18);
        this.sessionModelDaoConfig = aVar19;
        aVar19.b(identityScopeType);
        AccountModelDao accountModelDao = new AccountModelDao(aVar3, this);
        this.accountModelDao = accountModelDao;
        ConfigModelDao configModelDao = new ConfigModelDao(aVar5, this);
        this.configModelDao = configModelDao;
        FolderModelDao folderModelDao = new FolderModelDao(aVar7, this);
        this.folderModelDao = folderModelDao;
        MessageModelDao messageModelDao = new MessageModelDao(aVar9, this);
        this.messageModelDao = messageModelDao;
        MixInboxModelDao mixInboxModelDao = new MixInboxModelDao(aVar11, this);
        this.mixInboxModelDao = mixInboxModelDao;
        NodeModelDao nodeModelDao = new NodeModelDao(aVar13, this);
        this.nodeModelDao = nodeModelDao;
        OfficialMessageModelDao officialMessageModelDao = new OfficialMessageModelDao(aVar15, this);
        this.officialMessageModelDao = officialMessageModelDao;
        OfficialTabModelDao officialTabModelDao = new OfficialTabModelDao(aVar17, this);
        this.officialTabModelDao = officialTabModelDao;
        SessionModelDao sessionModelDao = new SessionModelDao(aVar19, this);
        this.sessionModelDao = sessionModelDao;
        registerDao(AccountModel.class, accountModelDao);
        registerDao(ConfigModel.class, configModelDao);
        registerDao(FolderModel.class, folderModelDao);
        registerDao(MessageModel.class, messageModelDao);
        registerDao(MixInboxModel.class, mixInboxModelDao);
        registerDao(NodeModel.class, nodeModelDao);
        registerDao(OfficialMessageModel.class, officialMessageModelDao);
        registerDao(OfficialTabModel.class, officialTabModelDao);
        registerDao(SessionModel.class, sessionModelDao);
    }

    public void clear() {
        ISurgeon iSurgeon = $surgeonFlag;
        if (InstrumentAPI.support(iSurgeon, "914119894")) {
            iSurgeon.surgeon$dispatch("914119894", new Object[]{this});
            return;
        }
        this.accountModelDaoConfig.a();
        this.configModelDaoConfig.a();
        this.folderModelDaoConfig.a();
        this.messageModelDaoConfig.a();
        this.mixInboxModelDaoConfig.a();
        this.nodeModelDaoConfig.a();
        this.officialMessageModelDaoConfig.a();
        this.officialTabModelDaoConfig.a();
        this.sessionModelDaoConfig.a();
    }

    public AccountModelDao getAccountModelDao() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1862916508") ? (AccountModelDao) iSurgeon.surgeon$dispatch("1862916508", new Object[]{this}) : this.accountModelDao;
    }

    public ConfigModelDao getConfigModelDao() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1821331262") ? (ConfigModelDao) iSurgeon.surgeon$dispatch("1821331262", new Object[]{this}) : this.configModelDao;
    }

    public FolderModelDao getFolderModelDao() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-1671439426") ? (FolderModelDao) iSurgeon.surgeon$dispatch("-1671439426", new Object[]{this}) : this.folderModelDao;
    }

    public MessageModelDao getMessageModelDao() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-2139385880") ? (MessageModelDao) iSurgeon.surgeon$dispatch("-2139385880", new Object[]{this}) : this.messageModelDao;
    }

    public MixInboxModelDao getMixInboxModelDao() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-540650818") ? (MixInboxModelDao) iSurgeon.surgeon$dispatch("-540650818", new Object[]{this}) : this.mixInboxModelDao;
    }

    public NodeModelDao getNodeModelDao() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1889793214") ? (NodeModelDao) iSurgeon.surgeon$dispatch("1889793214", new Object[]{this}) : this.nodeModelDao;
    }

    public OfficialMessageModelDao getOfficialMessageModelDao() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "1935907774") ? (OfficialMessageModelDao) iSurgeon.surgeon$dispatch("1935907774", new Object[]{this}) : this.officialMessageModelDao;
    }

    public OfficialTabModelDao getOfficialTabModelDao() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "212929698") ? (OfficialTabModelDao) iSurgeon.surgeon$dispatch("212929698", new Object[]{this}) : this.officialTabModelDao;
    }

    public SessionModelDao getSessionModelDao() {
        ISurgeon iSurgeon = $surgeonFlag;
        return InstrumentAPI.support(iSurgeon, "-883825206") ? (SessionModelDao) iSurgeon.surgeon$dispatch("-883825206", new Object[]{this}) : this.sessionModelDao;
    }
}
