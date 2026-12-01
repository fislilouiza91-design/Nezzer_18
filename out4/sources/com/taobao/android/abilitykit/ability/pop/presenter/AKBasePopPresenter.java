package com.taobao.android.abilitykit.ability.pop.presenter;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import com.alibaba.fastjson.JSONObject;
import com.taobao.analysis.StageType;
import com.taobao.android.abilitykit.AKAbilityRuntimeContext;
import com.taobao.android.abilitykit.AKUIAbilityRuntimeContext;
import com.taobao.android.abilitykit.ability.LoadingAbility;
import com.taobao.android.abilitykit.ability.pop.model.AKPopParams;
import com.taobao.android.abilitykit.ability.pop.render.AKPopContainer;
import com.taobao.android.abilitykit.ability.pop.render.IAKPopContainer;
import com.taobao.android.abilitykit.ability.pop.render.IAKPopRender;
import com.taobao.android.abilitykit.ability.storage.LocalStorageAbility;
import com.taobao.android.tcrash.config.Constants;
import com.taobao.android.ultron.datamodel.imp.ProtocolConst;
import com.taobao.downloader.adpater.Monitor;
import java.util.Stack;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.i;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes4.dex */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\b&\u0018\u0000 C*\b\b\u0000\u0010\u0002*\u00020\u0001*\b\b\u0001\u0010\u0004*\u00020\u00032\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00052\u00020\u0006:\u0002CDB\u0007¢\u0006\u0004\b\u0007\u0010\bJ1\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\t\u001a\u00028\u00012\u0006\u0010\n\u001a\u00028\u00002\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J;\u0010\u0016\u001a\u00020\u000f2\u0006\u0010\n\u001a\u00028\u00002\u0006\u0010\u0012\u001a\u00020\u000b2\b\u0010\u0013\u001a\u0004\u0018\u00010\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0015\u001a\u00020\u0014H&¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u000fH&¢\u0006\u0004\b\u0018\u0010\bJ\u000f\u0010\u0019\u001a\u00020\u000fH\u0004¢\u0006\u0004\b\u0019\u0010\bJ\u000f\u0010\u001a\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u001a\u0010\bJ!\u0010\u001f\u001a\u00020\u000f2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b\u001f\u0010 J\u001f\u0010$\u001a\u00020\u000f2\u0006\u0010\"\u001a\u00020!2\u0006\u0010#\u001a\u00020!H\u0016¢\u0006\u0004\b$\u0010%J\u0019\u0010&\u001a\u00020\u000f2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0016¢\u0006\u0004\b&\u0010'J#\u0010)\u001a\u00020\u000f2\u0014\u0010\u0012\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0018\u00010(¢\u0006\u0004\b)\u0010*J!\u0010-\u001a\u00020\u000f2\u0012\u0010,\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010+¢\u0006\u0004\b-\u0010.R\u0018\u0010/\u001a\u0004\u0018\u00010\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u00100R$\u00101\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0018\u00010(8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u00102R$\u00103\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0018\u00010+8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u00104R\u0018\u00105\u001a\u0004\u0018\u00010\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u00106R\u0018\u00108\u001a\u0004\u0018\u0001078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b8\u00109R$\u0010;\u001a\u0004\u0018\u00010:8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b;\u0010<\u001a\u0004\b=\u0010>\"\u0004\b?\u0010@R\u0018\u0010A\u001a\u0004\u0018\u00018\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bA\u0010B¨\u0006E"}, d2 = {"Lcom/taobao/android/abilitykit/ability/pop/presenter/AKBasePopPresenter;", "Lcom/taobao/android/abilitykit/ability/pop/model/AKPopParams;", "PARAMS", "Lcom/taobao/android/abilitykit/AKUIAbilityRuntimeContext;", Constants.CONTEXT, "Lcom/taobao/android/abilitykit/ability/pop/presenter/IAKPopPresenter;", "Lcom/taobao/android/abilitykit/ability/pop/render/IAKPopContainer$Callback;", "<init>", "()V", "akContext", "params", "Landroid/view/View;", "viewAttachTo", "", "bottomMargin", "Lkotlin/l;", LoadingAbility.API_SHOW, "(Lcom/taobao/android/abilitykit/AKUIAbilityRuntimeContext;Lcom/taobao/android/abilitykit/ability/pop/model/AKPopParams;Landroid/view/View;I)V", ProtocolConst.KEY_CONTAINER, "viewRoot", "Lcom/taobao/android/abilitykit/ability/pop/presenter/IAKPopPresenter$IAkPopDismissListener;", "listener", "doShow", "(Lcom/taobao/android/abilitykit/ability/pop/model/AKPopParams;Landroid/view/View;Landroid/view/View;Landroid/view/View;Lcom/taobao/android/abilitykit/ability/pop/presenter/IAKPopPresenter$IAkPopDismissListener;)V", "doDismiss", "doOnDismiss", "onDismissAnimationEnd", "Lcom/alibaba/fastjson/JSONObject;", "data", "", "withAnimation", "dismiss", "(Lcom/alibaba/fastjson/JSONObject;Z)V", "", "widthRate", "heightRate", "changeSize", "(FF)V", "setOnDismissListener", "(Lcom/taobao/android/abilitykit/ability/pop/presenter/IAKPopPresenter$IAkPopDismissListener;)V", "Lcom/taobao/android/abilitykit/ability/pop/render/IAKPopContainer;", "setContainer", "(Lcom/taobao/android/abilitykit/ability/pop/render/IAKPopContainer;)V", "Lcom/taobao/android/abilitykit/ability/pop/render/IAKPopRender;", StageType.RENDER, "setRender", "(Lcom/taobao/android/abilitykit/ability/pop/render/IAKPopRender;)V", "mListener", "Lcom/taobao/android/abilitykit/ability/pop/presenter/IAKPopPresenter$IAkPopDismissListener;", "mContainer", "Lcom/taobao/android/abilitykit/ability/pop/render/IAKPopContainer;", "mRender", "Lcom/taobao/android/abilitykit/ability/pop/render/IAKPopRender;", "mResultData", "Lcom/alibaba/fastjson/JSONObject;", "", "mPopId", "Ljava/lang/String;", "Landroid/content/Context;", "mContext", "Landroid/content/Context;", "getMContext", "()Landroid/content/Context;", "setMContext", "(Landroid/content/Context;)V", "mAkContext", "Lcom/taobao/android/abilitykit/AKUIAbilityRuntimeContext;", "Companion", "PopManager", "ability_kit_release"}, k = 1, mv = {1, 4, 0})
public abstract class AKBasePopPresenter<PARAMS extends AKPopParams, CONTEXT extends AKUIAbilityRuntimeContext> implements IAKPopPresenter<PARAMS, CONTEXT>, IAKPopContainer.Callback {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static PopManager gPopMgr = new PopManager();
    private CONTEXT mAkContext;
    private IAKPopContainer<PARAMS, CONTEXT> mContainer;

    @Nullable
    private Context mContext;
    private IAKPopPresenter.IAkPopDismissListener mListener;
    private String mPopId;
    private IAKPopRender<PARAMS, CONTEXT> mRender;
    private JSONObject mResultData;

    @Metadata(bv = {1, 0, 2}, d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J$\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0007J\u0012\u0010\u0011\u001a\u00020\u00042\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0002J&\u0010\u0014\u001a\f\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0018\u00010\u00152\b\u0010\u0012\u001a\u0004\u0018\u00010\u00132\b\u0010\u0016\u001a\u0004\u0018\u00010\u000eH\u0007R\u001a\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\b¨\u0006\u0017"}, d2 = {"Lcom/taobao/android/abilitykit/ability/pop/presenter/AKBasePopPresenter$Companion;", "", "()V", "gPopMgr", "Lcom/taobao/android/abilitykit/ability/pop/presenter/AKBasePopPresenter$PopManager;", "getGPopMgr", "()Lcom/taobao/android/abilitykit/ability/pop/presenter/AKBasePopPresenter$PopManager;", "setGPopMgr", "(Lcom/taobao/android/abilitykit/ability/pop/presenter/AKBasePopPresenter$PopManager;)V", "dismissById", "", "akContext", "Lcom/taobao/android/abilitykit/AKAbilityRuntimeContext;", "pPopId", "", "data", "Lcom/alibaba/fastjson/JSONObject;", "getPopMgr", "ctx", "Landroid/content/Context;", "getPopPresenter", "Lcom/taobao/android/abilitykit/ability/pop/presenter/AKBasePopPresenter;", AKPopParams.KEY_POP_ID, "ability_kit_release"}, k = 1, mv = {1, 1, 9})
    public static final class Companion {
        private Companion() {
        }

        private final PopManager getGPopMgr() {
            return AKBasePopPresenter.gPopMgr;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final PopManager getPopMgr(Context ctx) {
            Window window;
            View decorView;
            if (!(ctx instanceof Activity)) {
                ctx = null;
            }
            Activity activity = (Activity) ctx;
            if (activity == null || (window = activity.getWindow()) == null || (decorView = window.getDecorView()) == null) {
                return getGPopMgr();
            }
            Object tag = decorView.getTag(2131365475);
            PopManager popManager = (PopManager) (tag instanceof PopManager ? tag : null);
            if (popManager != null) {
                return popManager;
            }
            PopManager popManager2 = new PopManager();
            decorView.setTag(2131365475, popManager2);
            return popManager2;
        }

        private final void setGPopMgr(PopManager popManager) {
            AKBasePopPresenter.gPopMgr = popManager;
        }

        @JvmStatic
        public final boolean dismissById(@NotNull AKAbilityRuntimeContext akContext, @Nullable String pPopId, @Nullable JSONObject data) {
            i.g(akContext, "akContext");
            AKBasePopPresenter<?, ?> aKBasePopPresenter = getPopMgr(akContext.getContext()).get$ability_kit_release(pPopId);
            if (aKBasePopPresenter == null) {
                return false;
            }
            aKBasePopPresenter.dismiss(data, true);
            return true;
        }

        @JvmStatic
        @Nullable
        public final AKBasePopPresenter<?, ?> getPopPresenter(@Nullable Context ctx, @Nullable String popId) {
            return getPopMgr(ctx).get$ability_kit_release(popId);
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\u00062\u000e\u0010\u0005\u001a\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u0004H\u0000¢\u0006\u0004\b\u0007\u0010\bJ#\u0010\u000e\u001a\f\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0018\u00010\u00042\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0000¢\u0006\u0004\b\f\u0010\rJ#\u0010\u0010\u001a\f\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0018\u00010\u00042\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0000¢\u0006\u0004\b\u000f\u0010\rR$\u0010\u0012\u001a\u0010\u0012\f\u0012\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00040\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/taobao/android/abilitykit/ability/pop/presenter/AKBasePopPresenter$PopManager;", "", "<init>", "()V", "Lcom/taobao/android/abilitykit/ability/pop/presenter/AKBasePopPresenter;", "p", "Lkotlin/l;", "add$ability_kit_release", "(Lcom/taobao/android/abilitykit/ability/pop/presenter/AKBasePopPresenter;)V", Monitor.POINT_ADD, "", AKPopParams.KEY_POP_ID, "remove$ability_kit_release", "(Ljava/lang/String;)Lcom/taobao/android/abilitykit/ability/pop/presenter/AKBasePopPresenter;", LocalStorageAbility.API_REMOVE, "get$ability_kit_release", LocalStorageAbility.API_GET, "Ljava/util/Stack;", "popStack", "Ljava/util/Stack;", "ability_kit_release"}, k = 1, mv = {1, 4, 0})
    public static final class PopManager {
        private Stack<AKBasePopPresenter<?, ?>> popStack = new Stack<>();

        public final void add$ability_kit_release(@NotNull AKBasePopPresenter<?, ?> p) {
            i.g(p, "p");
            this.popStack.add(p);
        }

        @Nullable
        public final AKBasePopPresenter<?, ?> get$ability_kit_release(@Nullable String popId) {
            if (popId == null) {
                return this.popStack.peek();
            }
            for (AKBasePopPresenter<?, ?> aKBasePopPresenter : this.popStack) {
                if (i.a(((AKBasePopPresenter) aKBasePopPresenter).mPopId, popId)) {
                    return aKBasePopPresenter;
                }
            }
            return null;
        }

        @Nullable
        public final AKBasePopPresenter<?, ?> remove$ability_kit_release(@Nullable String popId) {
            if (popId == null) {
                return this.popStack.pop();
            }
            AKBasePopPresenter<?, ?> aKBasePopPresenter = get$ability_kit_release(popId);
            if (aKBasePopPresenter == null) {
                return null;
            }
            this.popStack.remove(aKBasePopPresenter);
            return aKBasePopPresenter;
        }
    }

    @JvmStatic
    public static final boolean dismissById(@NotNull AKAbilityRuntimeContext aKAbilityRuntimeContext, @Nullable String str, @Nullable JSONObject jSONObject) {
        i.g(aKAbilityRuntimeContext, "akContext");
        return INSTANCE.dismissById(aKAbilityRuntimeContext, str, jSONObject);
    }

    @JvmStatic
    @Nullable
    public static final AKBasePopPresenter<?, ?> getPopPresenter(@Nullable Context context, @Nullable String str) {
        return INSTANCE.getPopPresenter(context, str);
    }

    @Override // com.taobao.android.abilitykit.ability.pop.presenter.IAKPopPresenter
    public void changeSize(float widthRate, float heightRate) {
        IAKPopContainer<PARAMS, CONTEXT> iAKPopContainer = this.mContainer;
        if (iAKPopContainer != null) {
            iAKPopContainer.changeSize(widthRate, heightRate);
        }
    }

    @Override // com.taobao.android.abilitykit.ability.pop.presenter.IAKPopPresenter
    public void dismiss(@Nullable JSONObject data, boolean withAnimation) {
        this.mResultData = data;
        if (!withAnimation) {
            doDismiss();
            return;
        }
        IAKPopContainer<PARAMS, CONTEXT> iAKPopContainer = this.mContainer;
        if (iAKPopContainer != null) {
            iAKPopContainer.doDismissAnimation();
        } else {
            i.m();
            throw null;
        }
    }

    public abstract void doDismiss();

    public final void doOnDismiss() {
        if (this.mPopId != null) {
            Companion companion = INSTANCE;
            CONTEXT context = this.mAkContext;
            companion.getPopMgr(context != null ? context.getContext() : null).remove$ability_kit_release(this.mPopId);
            IAKPopPresenter.IAkPopDismissListener iAkPopDismissListener = this.mListener;
            if (iAkPopDismissListener != null) {
                iAkPopDismissListener.onDismiss(this.mResultData);
            }
            this.mPopId = null;
        }
    }

    public abstract void doShow(@NotNull PARAMS params, @NotNull View container, @Nullable View viewRoot, @Nullable View viewAttachTo, @NotNull IAKPopPresenter.IAkPopDismissListener listener);

    @Nullable
    public final Context getMContext() {
        return this.mContext;
    }

    @Override // com.taobao.android.abilitykit.ability.pop.render.IAKPopContainer.Callback
    public void onDismissAnimationEnd() {
        doDismiss();
    }

    public final void setContainer(@Nullable IAKPopContainer<PARAMS, CONTEXT> container) {
        this.mContainer = container;
    }

    public final void setMContext(@Nullable Context context) {
        this.mContext = context;
    }

    @Override // com.taobao.android.abilitykit.ability.pop.presenter.IAKPopPresenter
    public void setOnDismissListener(@Nullable IAKPopPresenter.IAkPopDismissListener listener) {
        this.mListener = listener;
    }

    public final void setRender(@NotNull IAKPopRender<PARAMS, CONTEXT> render) {
        i.g(render, StageType.RENDER);
        this.mRender = render;
    }

    @Override // com.taobao.android.abilitykit.ability.pop.presenter.IAKPopPresenter
    public void show(@NotNull final CONTEXT akContext, @NotNull final PARAMS params, @Nullable final View viewAttachTo, int bottomMargin) {
        i.g(akContext, "akContext");
        i.g(params, "params");
        this.mPopId = params.popId;
        this.mAkContext = akContext;
        Context context = akContext.getContext();
        if (context != null) {
            this.mContext = context;
            PopManager popMgr = INSTANCE.getPopMgr(context);
            AKBasePopPresenter<?, ?> aKBasePopPresenterRemove$ability_kit_release = popMgr.remove$ability_kit_release(params.popId);
            if (aKBasePopPresenterRemove$ability_kit_release != null) {
                aKBasePopPresenterRemove$ability_kit_release.dismiss(null, false);
            }
            popMgr.add$ability_kit_release(this);
            IAKPopContainer aKPopContainer = this.mContainer;
            if (aKPopContainer == null) {
                Context context2 = this.mContext;
                if (context2 == null) {
                    i.m();
                    throw null;
                }
                aKPopContainer = new AKPopContainer(context2);
                this.mContainer = aKPopContainer;
            }
            IAKPopContainer.Callback callback = new IAKPopContainer.Callback() { // from class: com.taobao.android.abilitykit.ability.pop.presenter.AKBasePopPresenter.show.3
                @Override // com.taobao.android.abilitykit.ability.pop.render.IAKPopContainer.Callback
                public final void onDismissAnimationEnd() {
                    AKBasePopPresenter.this.doDismiss();
                }
            };
            IAKPopRender<PARAMS, CONTEXT> iAKPopRender = this.mRender;
            if (iAKPopRender == null) {
                i.m();
                throw null;
            }
            ViewGroup viewGroupOnCreateView = aKPopContainer.onCreateView(akContext, params, viewAttachTo, callback, iAKPopRender);
            i.b(viewGroupOnCreateView, "containerView");
            doShow(params, viewGroupOnCreateView, akContext.getView(), viewAttachTo, new IAKPopPresenter.IAkPopDismissListener() { // from class: com.taobao.android.abilitykit.ability.pop.presenter.AKBasePopPresenter$show$$inlined$let$lambda$1
                @Override // com.taobao.android.abilitykit.ability.pop.presenter.IAKPopPresenter.IAkPopDismissListener
                public final void onDismiss(@Nullable JSONObject jSONObject) {
                    this.this$0.doOnDismiss();
                }
            });
        }
    }
}
