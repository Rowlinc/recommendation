package com.morgan.recommendationdemo01.config;

import com.fasterxml.jackson.databind.ser.std.ToStringSerializer;
import org.springframework.boot.autoconfigure.jackson.Jackson2ObjectMapperBuilderCustomizer;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class JacksonConfig {
    @Bean
    public Jackson2ObjectMapperBuilderCustomizer serializer() {
        return builder -> builder.serializerByType(Long.class, ToStringSerializer.instance);
    }
}

//package com.morgan.recommendationdemo01.config;
//
//import com.fasterxml.jackson.core.JsonParser;
//import com.fasterxml.jackson.core.JsonProcessingException;
//import com.fasterxml.jackson.databind.DeserializationContext;
//import com.fasterxml.jackson.databind.JsonDeserializer;
//import com.fasterxml.jackson.databind.deser.std.NumberDeserializers;
//import com.fasterxml.jackson.databind.ser.std.ToStringSerializer;
//import org.springframework.boot.autoconfigure.jackson.Jackson2ObjectMapperBuilderCustomizer;
//import org.springframework.context.annotation.Bean;
//import org.springframework.context.annotation.Configuration;
//
//import java.io.IOException;
//
//@Configuration
//public class JacksonConfig {
//
//    @Bean
//    public Jackson2ObjectMapperBuilderCustomizer jacksonCustomizer() {
//        return builder -> {
//            // 1. 序列化：Long → String（输出时）
//            builder.serializers(ToStringSerializer.instance);
//
//            // 2. 反序列化：处理各种输入情况（输入时）
//            builder.deserializerByType(Long.class, new JsonDeserializer<Long>() {
//                @Override
//                public Long deserialize(JsonParser p, DeserializationContext ctx)
//                        throws IOException {
//
//                    // 获取原始值
//                    String textValue = p.getText();
//
//                    // 处理空值
//                    if (textValue == null || textValue.trim().isEmpty()) {
//                        return null;
//                    }
//
//                    try {
//                        // 如果是数字字符串，转为Long
//                        return Long.parseLong(textValue.trim());
//                    } catch (NumberFormatException e) {
//                        // 如果不是纯数字，尝试用默认的Long反序列化器
//                        return ctx.readValue(p, Long.class);
//                    }
//                }
//            });
//        };
//    }
//}