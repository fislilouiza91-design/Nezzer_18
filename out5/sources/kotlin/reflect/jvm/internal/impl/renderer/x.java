package kotlin.reflect.jvm.internal.impl.renderer;

import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.collections.EmptySet;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
@SourceDebugExtension({"SMAP\nDescriptorRendererOptionsImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DescriptorRendererOptionsImpl.kt\norg/jetbrains/kotlin/renderer/DescriptorRendererOptionsImpl\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Delegates.kt\nkotlin/properties/Delegates\n*L\n1#1,137:1\n1#2:138\n51#3,3:139\n*S KotlinDebug\n*F\n+ 1 DescriptorRendererOptionsImpl.kt\norg/jetbrains/kotlin/renderer/DescriptorRendererOptionsImpl\n*L\n60#1:139,3\n*E\n"})
public final class x implements t {
    public static final /* synthetic */ kotlin.reflect.l<Object>[] Y;

    @NotNull
    public final w A;

    @NotNull
    public final w B;

    @NotNull
    public final w C;

    @NotNull
    public final w D;

    @NotNull
    public final w E;

    @NotNull
    public final w F;

    @NotNull
    public final w G;

    @NotNull
    public final w H;

    @NotNull
    public final w I;

    @NotNull
    public final w J;

    @NotNull
    public final w K;

    @NotNull
    public final w L;

    @NotNull
    public final w M;

    @NotNull
    public final w N;

    @NotNull
    public final w O;

    @NotNull
    public final w P;

    @NotNull
    public final w Q;

    @NotNull
    public final w R;

    @NotNull
    public final w S;

    @NotNull
    public final w T;

    @NotNull
    public final w U;

    @NotNull
    public final w V;

    @NotNull
    public final w W;

    @NotNull
    public final w X;
    public boolean a;

    @NotNull
    public final w b = new w(a.c.a, this);

    @NotNull
    public final w c;

    @NotNull
    public final w d;

    @NotNull
    public final w e;

    @NotNull
    public final w f;

    @NotNull
    public final w g;

    @NotNull
    public final w h;

    @NotNull
    public final w i;

    @NotNull
    public final w j;

    @NotNull
    public final w k;

    @NotNull
    public final w l;

    @NotNull
    public final w m;

    @NotNull
    public final w n;

    @NotNull
    public final w o;

    @NotNull
    public final w p;

    @NotNull
    public final w q;

    @NotNull
    public final w r;

    @NotNull
    public final w s;

    @NotNull
    public final w t;

    @NotNull
    public final w u;

    @NotNull
    public final w v;

    @NotNull
    public final w w;

    @NotNull
    public final w x;

    @NotNull
    public final w y;

    @NotNull
    public final w z;

    static {
        MutablePropertyReference1Impl mutablePropertyReference1Impl = new MutablePropertyReference1Impl(x.class, "classifierNamePolicy", "getClassifierNamePolicy()Lorg/jetbrains/kotlin/renderer/ClassifierNamePolicy;", 0);
        kotlin.jvm.internal.m mVar = kotlin.jvm.internal.l.a;
        Y = new kotlin.reflect.l[]{mVar.mutableProperty1(mutablePropertyReference1Impl), android.taobao.windvane.jsbridge.a.b(x.class, "withDefinedIn", "getWithDefinedIn()Z", 0, mVar), android.taobao.windvane.jsbridge.a.b(x.class, "withSourceFileForTopLevel", "getWithSourceFileForTopLevel()Z", 0, mVar), android.taobao.windvane.jsbridge.a.b(x.class, "modifiers", "getModifiers()Ljava/util/Set;", 0, mVar), android.taobao.windvane.jsbridge.a.b(x.class, "startFromName", "getStartFromName()Z", 0, mVar), android.taobao.windvane.jsbridge.a.b(x.class, "startFromDeclarationKeyword", "getStartFromDeclarationKeyword()Z", 0, mVar), android.taobao.windvane.jsbridge.a.b(x.class, "debugMode", "getDebugMode()Z", 0, mVar), android.taobao.windvane.jsbridge.a.b(x.class, "classWithPrimaryConstructor", "getClassWithPrimaryConstructor()Z", 0, mVar), android.taobao.windvane.jsbridge.a.b(x.class, "verbose", "getVerbose()Z", 0, mVar), android.taobao.windvane.jsbridge.a.b(x.class, "unitReturnType", "getUnitReturnType()Z", 0, mVar), android.taobao.windvane.jsbridge.a.b(x.class, "withoutReturnType", "getWithoutReturnType()Z", 0, mVar), android.taobao.windvane.jsbridge.a.b(x.class, "enhancedTypes", "getEnhancedTypes()Z", 0, mVar), android.taobao.windvane.jsbridge.a.b(x.class, "normalizedVisibilities", "getNormalizedVisibilities()Z", 0, mVar), android.taobao.windvane.jsbridge.a.b(x.class, "renderDefaultVisibility", "getRenderDefaultVisibility()Z", 0, mVar), android.taobao.windvane.jsbridge.a.b(x.class, "renderDefaultModality", "getRenderDefaultModality()Z", 0, mVar), android.taobao.windvane.jsbridge.a.b(x.class, "renderConstructorDelegation", "getRenderConstructorDelegation()Z", 0, mVar), android.taobao.windvane.jsbridge.a.b(x.class, "renderPrimaryConstructorParametersAsProperties", "getRenderPrimaryConstructorParametersAsProperties()Z", 0, mVar), android.taobao.windvane.jsbridge.a.b(x.class, "actualPropertiesInPrimaryConstructor", "getActualPropertiesInPrimaryConstructor()Z", 0, mVar), android.taobao.windvane.jsbridge.a.b(x.class, "uninferredTypeParameterAsName", "getUninferredTypeParameterAsName()Z", 0, mVar), android.taobao.windvane.jsbridge.a.b(x.class, "includePropertyConstant", "getIncludePropertyConstant()Z", 0, mVar), android.taobao.windvane.jsbridge.a.b(x.class, "propertyConstantRenderer", "getPropertyConstantRenderer()Lkotlin/jvm/functions/Function1;", 0, mVar), android.taobao.windvane.jsbridge.a.b(x.class, "withoutTypeParameters", "getWithoutTypeParameters()Z", 0, mVar), android.taobao.windvane.jsbridge.a.b(x.class, "withoutSuperTypes", "getWithoutSuperTypes()Z", 0, mVar), android.taobao.windvane.jsbridge.a.b(x.class, "typeNormalizer", "getTypeNormalizer()Lkotlin/jvm/functions/Function1;", 0, mVar), android.taobao.windvane.jsbridge.a.b(x.class, "defaultParameterValueRenderer", "getDefaultParameterValueRenderer()Lkotlin/jvm/functions/Function1;", 0, mVar), android.taobao.windvane.jsbridge.a.b(x.class, "secondaryConstructorsAsPrimary", "getSecondaryConstructorsAsPrimary()Z", 0, mVar), android.taobao.windvane.jsbridge.a.b(x.class, "overrideRenderingPolicy", "getOverrideRenderingPolicy()Lorg/jetbrains/kotlin/renderer/OverrideRenderingPolicy;", 0, mVar), android.taobao.windvane.jsbridge.a.b(x.class, "valueParametersHandler", "getValueParametersHandler()Lorg/jetbrains/kotlin/renderer/DescriptorRenderer$ValueParametersHandler;", 0, mVar), android.taobao.windvane.jsbridge.a.b(x.class, "textFormat", "getTextFormat()Lorg/jetbrains/kotlin/renderer/RenderingFormat;", 0, mVar), android.taobao.windvane.jsbridge.a.b(x.class, "parameterNameRenderingPolicy", "getParameterNameRenderingPolicy()Lorg/jetbrains/kotlin/renderer/ParameterNameRenderingPolicy;", 0, mVar), android.taobao.windvane.jsbridge.a.b(x.class, "receiverAfterName", "getReceiverAfterName()Z", 0, mVar), android.taobao.windvane.jsbridge.a.b(x.class, "renderCompanionObjectName", "getRenderCompanionObjectName()Z", 0, mVar), android.taobao.windvane.jsbridge.a.b(x.class, "propertyAccessorRenderingPolicy", "getPropertyAccessorRenderingPolicy()Lorg/jetbrains/kotlin/renderer/PropertyAccessorRenderingPolicy;", 0, mVar), android.taobao.windvane.jsbridge.a.b(x.class, "renderDefaultAnnotationArguments", "getRenderDefaultAnnotationArguments()Z", 0, mVar), android.taobao.windvane.jsbridge.a.b(x.class, "eachAnnotationOnNewLine", "getEachAnnotationOnNewLine()Z", 0, mVar), android.taobao.windvane.jsbridge.a.b(x.class, "excludedAnnotationClasses", "getExcludedAnnotationClasses()Ljava/util/Set;", 0, mVar), android.taobao.windvane.jsbridge.a.b(x.class, "excludedTypeAnnotationClasses", "getExcludedTypeAnnotationClasses()Ljava/util/Set;", 0, mVar), android.taobao.windvane.jsbridge.a.b(x.class, "annotationFilter", "getAnnotationFilter()Lkotlin/jvm/functions/Function1;", 0, mVar), android.taobao.windvane.jsbridge.a.b(x.class, "annotationArgumentsRenderingPolicy", "getAnnotationArgumentsRenderingPolicy()Lorg/jetbrains/kotlin/renderer/AnnotationArgumentsRenderingPolicy;", 0, mVar), android.taobao.windvane.jsbridge.a.b(x.class, "alwaysRenderModifiers", "getAlwaysRenderModifiers()Z", 0, mVar), mVar.mutableProperty1(new MutablePropertyReference1Impl(x.class, "renderConstructorKeyword", "getRenderConstructorKeyword()Z", 0)), android.taobao.windvane.jsbridge.a.b(x.class, "renderUnabbreviatedType", "getRenderUnabbreviatedType()Z", 0, mVar), android.taobao.windvane.jsbridge.a.b(x.class, "renderTypeExpansions", "getRenderTypeExpansions()Z", 0, mVar), android.taobao.windvane.jsbridge.a.b(x.class, "renderAbbreviatedTypeComments", "getRenderAbbreviatedTypeComments()Z", 0, mVar), android.taobao.windvane.jsbridge.a.b(x.class, "includeAdditionalModifiers", "getIncludeAdditionalModifiers()Z", 0, mVar), android.taobao.windvane.jsbridge.a.b(x.class, "parameterNamesInFunctionalTypes", "getParameterNamesInFunctionalTypes()Z", 0, mVar), android.taobao.windvane.jsbridge.a.b(x.class, "renderFunctionContracts", "getRenderFunctionContracts()Z", 0, mVar), android.taobao.windvane.jsbridge.a.b(x.class, "presentableUnresolvedTypes", "getPresentableUnresolvedTypes()Z", 0, mVar), android.taobao.windvane.jsbridge.a.b(x.class, "boldOnlyForNamesInHtml", "getBoldOnlyForNamesInHtml()Z", 0, mVar), android.taobao.windvane.jsbridge.a.b(x.class, "informativeErrorType", "getInformativeErrorType()Z", 0, mVar)};
    }

    public x() {
        Boolean bool = Boolean.TRUE;
        this.c = new w(bool, this);
        this.d = new w(bool, this);
        this.e = new w(DescriptorRendererModifier.ALL_EXCEPT_ANNOTATIONS, this);
        Boolean bool2 = Boolean.FALSE;
        this.f = new w(bool2, this);
        this.g = new w(bool2, this);
        this.h = new w(bool2, this);
        this.i = new w(bool2, this);
        this.j = new w(bool2, this);
        this.k = new w(bool, this);
        this.l = new w(bool2, this);
        this.m = new w(bool2, this);
        this.n = new w(bool2, this);
        this.o = new w(bool, this);
        this.p = new w(bool, this);
        this.q = new w(bool2, this);
        this.r = new w(bool2, this);
        this.s = new w(bool2, this);
        this.t = new w(bool2, this);
        this.u = new w(bool2, this);
        this.v = new w(null, this);
        this.w = new w(bool2, this);
        this.x = new w(bool2, this);
        this.y = new w(u.a, this);
        this.z = new w(v.a, this);
        this.A = new w(bool, this);
        this.B = new w(OverrideRenderingPolicy.RENDER_OPEN, this);
        this.C = new w(m.b.a.a, this);
        this.D = new w(RenderingFormat.PLAIN, this);
        this.E = new w(ParameterNameRenderingPolicy.ALL, this);
        this.F = new w(bool2, this);
        this.G = new w(bool2, this);
        this.H = new w(PropertyAccessorRenderingPolicy.DEBUG, this);
        this.I = new w(bool2, this);
        this.J = new w(bool2, this);
        this.K = new w(EmptySet.INSTANCE, this);
        this.L = new w(y.a, this);
        this.M = new w(null, this);
        this.N = new w(AnnotationArgumentsRenderingPolicy.NO_ARGUMENTS, this);
        this.O = new w(bool2, this);
        this.P = new w(bool, this);
        this.Q = new w(bool, this);
        this.R = new w(bool2, this);
        this.S = new w(bool2, this);
        this.T = new w(bool, this);
        this.U = new w(bool, this);
        new w(bool2, this);
        this.V = new w(bool2, this);
        this.W = new w(bool2, this);
        this.X = new w(bool, this);
    }

    @Override // kotlin.reflect.jvm.internal.impl.renderer.t
    public final void a() {
        this.F.a(this, Y[30], Boolean.TRUE);
    }

    @Override // kotlin.reflect.jvm.internal.impl.renderer.t
    public final void b() {
        this.G.a(this, Y[31], Boolean.TRUE);
    }

    @Override // kotlin.reflect.jvm.internal.impl.renderer.t
    public final void c(@NotNull ParameterNameRenderingPolicy parameterNameRenderingPolicy) {
        kotlin.jvm.internal.i.f(parameterNameRenderingPolicy, "<set-?>");
        this.E.a(this, Y[29], parameterNameRenderingPolicy);
    }

    @Override // kotlin.reflect.jvm.internal.impl.renderer.t
    public final void d() {
        this.w.a(this, Y[21], Boolean.TRUE);
    }

    @Override // kotlin.reflect.jvm.internal.impl.renderer.t
    public final void e(@NotNull RenderingFormat renderingFormat) {
        kotlin.jvm.internal.i.f(renderingFormat, "<set-?>");
        this.D.a(this, Y[28], renderingFormat);
    }

    @Override // kotlin.reflect.jvm.internal.impl.renderer.t
    public final void f() {
        this.f.a(this, Y[4], Boolean.TRUE);
    }

    @Override // kotlin.reflect.jvm.internal.impl.renderer.t
    @NotNull
    public final Set<kotlin.reflect.jvm.internal.impl.name.c> g() {
        return (Set) this.L.b(this, Y[36]);
    }

    @Override // kotlin.reflect.jvm.internal.impl.renderer.t
    public final void h() {
        this.x.a(this, Y[22], Boolean.TRUE);
    }

    @Override // kotlin.reflect.jvm.internal.impl.renderer.t
    public final void i() {
        this.h.a(this, Y[6], Boolean.TRUE);
    }

    @Override // kotlin.reflect.jvm.internal.impl.renderer.t
    public final void j(@NotNull Set<? extends DescriptorRendererModifier> set) {
        kotlin.jvm.internal.i.f(set, "<set-?>");
        this.e.a(this, Y[3], set);
    }

    @Override // kotlin.reflect.jvm.internal.impl.renderer.t
    public final void k(@NotNull LinkedHashSet linkedHashSet) {
        this.L.a(this, Y[36], linkedHashSet);
    }

    @Override // kotlin.reflect.jvm.internal.impl.renderer.t
    public final void l(@NotNull a aVar) {
        this.b.a(this, Y[0], aVar);
    }

    @Override // kotlin.reflect.jvm.internal.impl.renderer.t
    public final void m() {
        this.c.a(this, Y[1], Boolean.FALSE);
    }

    public final boolean n() {
        return ((Boolean) this.h.b(this, Y[6])).booleanValue();
    }
}
