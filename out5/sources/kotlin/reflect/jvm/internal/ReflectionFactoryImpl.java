package kotlin.reflect.jvm.internal;

import java.util.Collections;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Pair;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.FunctionReference;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.MutablePropertyReference0;
import kotlin.jvm.internal.MutablePropertyReference1;
import kotlin.jvm.internal.MutablePropertyReference2;
import kotlin.jvm.internal.PropertyReference0;
import kotlin.jvm.internal.PropertyReference1;
import kotlin.jvm.internal.PropertyReference2;
import kotlin.reflect.KFunction;
import kotlin.reflect.KVariance;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes5.dex */
public class ReflectionFactoryImpl extends kotlin.jvm.internal.m {
    public static void clearCaches() {
        g.a.b.clear();
        g.b.b.clear();
        g.c.b.clear();
        g.d.b.clear();
        g.e.b.clear();
        s2.a.clear();
    }

    private static KDeclarationContainerImpl getOwner(CallableReference callableReference) {
        kotlin.reflect.g owner = callableReference.getOwner();
        return owner instanceof KDeclarationContainerImpl ? (KDeclarationContainerImpl) owner : j.a;
    }

    @Override // kotlin.jvm.internal.m
    public kotlin.reflect.d createKotlinClass(Class cls) {
        return new KClassImpl(cls);
    }

    @Override // kotlin.jvm.internal.m
    public KFunction function(FunctionReference functionReference) {
        KDeclarationContainerImpl container = getOwner(functionReference);
        String name = functionReference.getName();
        String signature = functionReference.getSignature();
        Object boundReceiver = functionReference.getBoundReceiver();
        kotlin.jvm.internal.i.f(container, "container");
        kotlin.jvm.internal.i.f(name, "name");
        kotlin.jvm.internal.i.f(signature, "signature");
        return new d1(container, name, signature, null, boundReceiver);
    }

    @Override // kotlin.jvm.internal.m
    public kotlin.reflect.d getOrCreateKotlinClass(Class cls) {
        return g.a(cls);
    }

    @Override // kotlin.jvm.internal.m
    public kotlin.reflect.g getOrCreateKotlinPackage(Class jClass, String str) {
        h hVar = g.a;
        kotlin.jvm.internal.i.f(jClass, "jClass");
        return (kotlin.reflect.g) g.b.a(jClass);
    }

    @Override // kotlin.jvm.internal.m
    public kotlin.reflect.p mutableCollectionType(kotlin.reflect.p type) {
        kotlin.jvm.internal.i.f(type, "type");
        kotlin.reflect.jvm.internal.impl.types.e0 e0Var = ((o2) type).a;
        if (!(e0Var instanceof kotlin.reflect.jvm.internal.impl.types.n0)) {
            throw new IllegalArgumentException(("Non-simple type cannot be a mutable collection type: " + type).toString());
        }
        kotlin.reflect.jvm.internal.impl.descriptors.f fVarB = e0Var.F0().b();
        kotlin.reflect.jvm.internal.impl.descriptors.d dVar = fVarB instanceof kotlin.reflect.jvm.internal.impl.descriptors.d ? (kotlin.reflect.jvm.internal.impl.descriptors.d) fVarB : null;
        if (dVar == null) {
            throw new IllegalArgumentException("Non-class type cannot be a mutable collection type: " + type);
        }
        kotlin.reflect.jvm.internal.impl.types.n0 n0Var = (kotlin.reflect.jvm.internal.impl.types.n0) e0Var;
        String str = kotlin.reflect.jvm.internal.impl.builtins.jvm.c.a;
        kotlin.reflect.jvm.internal.impl.name.c cVar = kotlin.reflect.jvm.internal.impl.builtins.jvm.c.k.get(DescriptorUtilsKt.h(dVar));
        if (cVar != null) {
            kotlin.reflect.jvm.internal.impl.types.e1 e1VarG = DescriptorUtilsKt.e(dVar).j(cVar).g();
            kotlin.jvm.internal.i.e(e1VarG, "getTypeConstructor(...)");
            return new o2(kotlin.reflect.jvm.internal.impl.types.h0.d(n0Var, e1VarG), null);
        }
        throw new IllegalArgumentException("Not a readonly collection: " + dVar);
    }

    @Override // kotlin.jvm.internal.m
    public kotlin.reflect.i mutableProperty0(MutablePropertyReference0 mutablePropertyReference0) {
        return new f1(getOwner(mutablePropertyReference0), mutablePropertyReference0.getName(), mutablePropertyReference0.getSignature(), mutablePropertyReference0.getBoundReceiver());
    }

    @Override // kotlin.jvm.internal.m
    public kotlin.reflect.j mutableProperty1(MutablePropertyReference1 mutablePropertyReference1) {
        return new h1(getOwner(mutablePropertyReference1), mutablePropertyReference1.getName(), mutablePropertyReference1.getSignature(), mutablePropertyReference1.getBoundReceiver());
    }

    @Override // kotlin.jvm.internal.m
    public kotlin.reflect.k mutableProperty2(MutablePropertyReference2 mutablePropertyReference2) {
        return new j1(getOwner(mutablePropertyReference2), mutablePropertyReference2.getName(), mutablePropertyReference2.getSignature());
    }

    @Override // kotlin.jvm.internal.m
    public kotlin.reflect.p nothingType(kotlin.reflect.p type) {
        kotlin.jvm.internal.i.f(type, "type");
        kotlin.reflect.jvm.internal.impl.types.e0 e0Var = ((o2) type).a;
        if (!(e0Var instanceof kotlin.reflect.jvm.internal.impl.types.n0)) {
            throw new IllegalArgumentException(("Non-simple type cannot be a Nothing type: " + type).toString());
        }
        kotlin.reflect.jvm.internal.impl.types.n0 n0Var = (kotlin.reflect.jvm.internal.impl.types.n0) e0Var;
        kotlin.reflect.jvm.internal.impl.types.e1 e1VarG = sw1.c.e(e0Var).k("Nothing").g();
        kotlin.jvm.internal.i.e(e1VarG, "getTypeConstructor(...)");
        return new o2(kotlin.reflect.jvm.internal.impl.types.h0.d(n0Var, e1VarG), null);
    }

    @Override // kotlin.jvm.internal.m
    public kotlin.reflect.p platformType(kotlin.reflect.p lowerBound, kotlin.reflect.p upperBound) {
        kotlin.jvm.internal.i.f(lowerBound, "lowerBound");
        kotlin.jvm.internal.i.f(upperBound, "upperBound");
        kotlin.reflect.jvm.internal.impl.types.e0 e0Var = ((o2) lowerBound).a;
        kotlin.jvm.internal.i.d(e0Var, "null cannot be cast to non-null type org.jetbrains.kotlin.types.SimpleType");
        kotlin.reflect.jvm.internal.impl.types.e0 e0Var2 = ((o2) upperBound).a;
        kotlin.jvm.internal.i.d(e0Var2, "null cannot be cast to non-null type org.jetbrains.kotlin.types.SimpleType");
        return new o2(kotlin.reflect.jvm.internal.impl.types.h0.a((kotlin.reflect.jvm.internal.impl.types.n0) e0Var, (kotlin.reflect.jvm.internal.impl.types.n0) e0Var2), null);
    }

    @Override // kotlin.jvm.internal.m
    public kotlin.reflect.m property0(PropertyReference0 propertyReference0) {
        return new v1(getOwner(propertyReference0), propertyReference0.getName(), propertyReference0.getSignature(), propertyReference0.getBoundReceiver());
    }

    @Override // kotlin.jvm.internal.m
    public kotlin.reflect.n property1(PropertyReference1 propertyReference1) {
        return new y1(getOwner(propertyReference1), propertyReference1.getName(), propertyReference1.getSignature(), propertyReference1.getBoundReceiver());
    }

    @Override // kotlin.jvm.internal.m
    public kotlin.reflect.o property2(PropertyReference2 propertyReference2) {
        return new b2(getOwner(propertyReference2), propertyReference2.getName(), propertyReference2.getSignature());
    }

    @Override // kotlin.jvm.internal.m
    public String renderLambdaToString(Lambda lambda) {
        return renderLambdaToString((kotlin.jvm.internal.g) lambda);
    }

    @Override // kotlin.jvm.internal.m
    public void setUpperBounds(kotlin.reflect.q qVar, List<kotlin.reflect.p> list) {
    }

    @Override // kotlin.jvm.internal.m
    public kotlin.reflect.p typeOf(kotlin.reflect.f fVar, List<kotlin.reflect.r> arguments, boolean z) {
        if (!(fVar instanceof kotlin.jvm.internal.c)) {
            return kotlin.reflect.full.b.a(fVar, arguments, z, Collections.EMPTY_LIST);
        }
        Class<?> jClass = ((kotlin.jvm.internal.c) fVar).getJClass();
        h hVar = g.a;
        kotlin.jvm.internal.i.f(jClass, "jClass");
        kotlin.jvm.internal.i.f(arguments, "arguments");
        if (arguments.isEmpty()) {
            return z ? (kotlin.reflect.p) g.d.a(jClass) : (kotlin.reflect.p) g.c.a(jClass);
        }
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) g.e.a(jClass);
        Pair pair = new Pair(arguments, Boolean.valueOf(z));
        Object obj = concurrentHashMap.get(pair);
        if (obj == null) {
            o2 o2VarA = kotlin.reflect.full.b.a(g.a(jClass), arguments, z, EmptyList.INSTANCE);
            Object objPutIfAbsent = concurrentHashMap.putIfAbsent(pair, o2VarA);
            obj = objPutIfAbsent == null ? o2VarA : objPutIfAbsent;
        }
        return (kotlin.reflect.p) obj;
    }

    @Override // kotlin.jvm.internal.m
    public kotlin.reflect.q typeParameter(Object obj, String str, KVariance kVariance, boolean z) {
        List<kotlin.reflect.q> typeParameters;
        if (obj instanceof kotlin.reflect.d) {
            typeParameters = ((kotlin.reflect.d) obj).getTypeParameters();
        } else {
            if (!(obj instanceof kotlin.reflect.c)) {
                throw new IllegalArgumentException(com.alibaba.fastjson.serializer.a.c(obj, "Type parameter container must be a class or a callable: "));
            }
            typeParameters = ((kotlin.reflect.c) obj).getTypeParameters();
        }
        for (kotlin.reflect.q qVar : typeParameters) {
            if (qVar.getName().equals(str)) {
                return qVar;
            }
        }
        throw new IllegalArgumentException("Type parameter " + str + " is not found in container: " + obj);
    }

    @Override // kotlin.jvm.internal.m
    public kotlin.reflect.d createKotlinClass(Class cls, String str) {
        return new KClassImpl(cls);
    }

    @Override // kotlin.jvm.internal.m
    public kotlin.reflect.d getOrCreateKotlinClass(Class cls, String str) {
        return g.a(cls);
    }

    @Override // kotlin.jvm.internal.m
    public String renderLambdaToString(kotlin.jvm.internal.g gVar) {
        d1 d1VarB;
        d1 d1VarA = kotlin.reflect.jvm.d.a(gVar);
        if (d1VarA == null || (d1VarB = z2.b(d1VarA)) == null) {
            return super.renderLambdaToString(gVar);
        }
        kotlin.reflect.jvm.internal.impl.renderer.s sVar = w2.a;
        kotlin.reflect.jvm.internal.impl.descriptors.t tVarO = d1VarB.i();
        StringBuilder sb = new StringBuilder();
        w2.a(sb, tVarO);
        List<kotlin.reflect.jvm.internal.impl.descriptors.f1> listE = tVarO.e();
        kotlin.jvm.internal.i.e(listE, "getValueParameters(...)");
        kotlin.collections.y.M(listE, sb, ", ", "(", ")", v2.a, 48);
        sb.append(" -> ");
        kotlin.reflect.jvm.internal.impl.types.e0 returnType = tVarO.getReturnType();
        kotlin.jvm.internal.i.c(returnType);
        sb.append(w2.d(returnType));
        return sb.toString();
    }
}
