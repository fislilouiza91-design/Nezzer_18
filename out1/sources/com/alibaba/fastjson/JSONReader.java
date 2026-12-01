package com.alibaba.fastjson;

import androidx.appcompat.view.menu.c;
import com.alibaba.aliexpress.gundam.ocean.exception.GdmRequestException;
import com.alibaba.fastjson.parser.DefaultJSONParser;
import com.alibaba.fastjson.parser.Feature;
import com.alibaba.fastjson.parser.JSONLexer;
import com.alibaba.fastjson.util.TypeUtils;
import java.io.Closeable;
import java.io.IOException;
import java.io.Reader;
import java.lang.reflect.Type;
import java.util.Map;

/* JADX INFO: loaded from: /data/data/com.termux/files/home/ImageSearchTarget/classes.dex */
public class JSONReader implements Closeable {
    private JSONStreamContext context;
    private final DefaultJSONParser parser;
    private Reader reader;

    public JSONReader(Reader reader) {
        this(new JSONLexer(readAll(reader)));
        this.reader = reader;
    }

    private void endStructure() {
        int i10;
        JSONStreamContext jSONStreamContext = this.context.parent;
        this.context = jSONStreamContext;
        if (jSONStreamContext == null) {
            return;
        }
        switch (jSONStreamContext.state) {
            case 1001:
            case 1003:
                i10 = 1002;
                break;
            case 1002:
                i10 = 1003;
                break;
            case GdmRequestException.CODE_JSONPROCESS_EXCEPTION /* 1004 */:
                i10 = GdmRequestException.CODE_IO_EXCEPTION;
                break;
            default:
                i10 = -1;
                break;
        }
        if (i10 != -1) {
            jSONStreamContext.state = i10;
        }
    }

    private void readAfter() {
        JSONStreamContext jSONStreamContext = this.context;
        int i10 = jSONStreamContext.state;
        int i11 = 1002;
        switch (i10) {
            case 1001:
            case 1003:
                break;
            case 1002:
                i11 = 1003;
                break;
            case GdmRequestException.CODE_JSONPROCESS_EXCEPTION /* 1004 */:
                i11 = GdmRequestException.CODE_IO_EXCEPTION;
                break;
            case GdmRequestException.CODE_IO_EXCEPTION /* 1005 */:
                i11 = -1;
                break;
            default:
                throw new JSONException(c.a(i10, "illegal state : "));
        }
        if (i11 != -1) {
            jSONStreamContext.state = i11;
        }
    }

    public static String readAll(Reader reader) {
        StringBuilder sb2 = new StringBuilder();
        try {
            char[] cArr = new char[2048];
            while (true) {
                int i10 = reader.read(cArr, 0, 2048);
                if (i10 < 0) {
                    return sb2.toString();
                }
                sb2.append(cArr, 0, i10);
            }
        } catch (Exception e10) {
            throw new JSONException("read string from reader error", e10);
        }
    }

    private void readBefore() {
        int i10 = this.context.state;
        switch (i10) {
            case 1001:
            case GdmRequestException.CODE_JSONPROCESS_EXCEPTION /* 1004 */:
                return;
            case 1002:
                this.parser.accept(17);
                return;
            case 1003:
            case GdmRequestException.CODE_IO_EXCEPTION /* 1005 */:
                this.parser.accept(16);
                return;
            default:
                throw new JSONException(c.a(i10, "illegal state : "));
        }
    }

    private void startStructure() {
        switch (this.context.state) {
            case 1001:
            case GdmRequestException.CODE_JSONPROCESS_EXCEPTION /* 1004 */:
                return;
            case 1002:
                this.parser.accept(17);
                return;
            case 1003:
            case GdmRequestException.CODE_IO_EXCEPTION /* 1005 */:
                this.parser.accept(16);
                return;
            default:
                throw new JSONException("illegal state : " + this.context.state);
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.parser.lexer.close();
        Reader reader = this.reader;
        if (reader != null) {
            try {
                reader.close();
            } catch (IOException e10) {
                throw new JSONException("closed reader error", e10);
            }
        }
    }

    public void config(Feature feature, boolean z10) {
        this.parser.config(feature, z10);
    }

    public void endArray() {
        this.parser.accept(15);
        endStructure();
    }

    public void endObject() {
        this.parser.accept(13);
        endStructure();
    }

    public boolean hasNext() {
        if (this.context == null) {
            throw new JSONException("context is null");
        }
        int i10 = this.parser.lexer.token();
        int i11 = this.context.state;
        switch (i11) {
            case 1001:
            case 1003:
                return i10 != 13;
            case 1002:
            default:
                throw new JSONException(c.a(i11, "illegal state : "));
            case GdmRequestException.CODE_JSONPROCESS_EXCEPTION /* 1004 */:
            case GdmRequestException.CODE_IO_EXCEPTION /* 1005 */:
                return i10 != 15;
        }
    }

    public int peek() {
        return this.parser.lexer.token();
    }

    public Integer readInteger() {
        Object obj;
        if (this.context == null) {
            obj = this.parser.parse();
        } else {
            readBefore();
            obj = this.parser.parse();
            readAfter();
        }
        return TypeUtils.castToInt(obj);
    }

    public Long readLong() {
        Object obj;
        if (this.context == null) {
            obj = this.parser.parse();
        } else {
            readBefore();
            obj = this.parser.parse();
            readAfter();
        }
        return TypeUtils.castToLong(obj);
    }

    public <T> T readObject(TypeReference<T> typeReference) {
        return (T) readObject(typeReference.type);
    }

    public String readString() {
        Object obj;
        if (this.context == null) {
            obj = this.parser.parse();
        } else {
            readBefore();
            obj = this.parser.parse();
            readAfter();
        }
        return TypeUtils.castToString(obj);
    }

    public void startArray() {
        if (this.context == null) {
            this.context = new JSONStreamContext(null, GdmRequestException.CODE_JSONPROCESS_EXCEPTION);
        } else {
            startStructure();
            this.context = new JSONStreamContext(this.context, GdmRequestException.CODE_JSONPROCESS_EXCEPTION);
        }
        this.parser.accept(14);
    }

    public void startObject() {
        if (this.context == null) {
            this.context = new JSONStreamContext(null, 1001);
        } else {
            startStructure();
            this.context = new JSONStreamContext(this.context, 1001);
        }
        this.parser.accept(12);
    }

    public <T> T readObject(Type type) {
        if (this.context == null) {
            return (T) this.parser.parseObject(type);
        }
        readBefore();
        T t7 = (T) this.parser.parseObject(type);
        readAfter();
        return t7;
    }

    public JSONReader(JSONLexer jSONLexer) {
        this(new DefaultJSONParser(jSONLexer));
    }

    public JSONReader(DefaultJSONParser defaultJSONParser) {
        this.parser = defaultJSONParser;
    }

    public <T> T readObject(Class<T> cls) {
        if (this.context == null) {
            return (T) this.parser.parseObject((Class) cls);
        }
        readBefore();
        T t7 = (T) this.parser.parseObject((Class) cls);
        readAfter();
        return t7;
    }

    public void readObject(Object obj) {
        if (this.context == null) {
            this.parser.parseObject(obj);
            return;
        }
        readBefore();
        this.parser.parseObject(obj);
        readAfter();
    }

    public Object readObject() {
        if (this.context == null) {
            return this.parser.parse();
        }
        readBefore();
        Object obj = this.parser.parse();
        readAfter();
        return obj;
    }

    public Object readObject(Map map) {
        if (this.context == null) {
            return this.parser.parseObject(map);
        }
        readBefore();
        Object object = this.parser.parseObject(map);
        readAfter();
        return object;
    }
}
