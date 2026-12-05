module easy.captcha.spring.boot.starter {
    requires easy.captcha.core;
    requires static lombok;
    requires java.desktop;
    requires java.logging;
    requires spring.boot;
    requires spring.context;
    requires spring.beans;
    requires spring.boot.autoconfigure;

    // RedisCaptchaStore 里用到了 StringRedisTemplate.scan(...)，它返回的
    // org.springframework.data.redis.core.Cursor extends
    // org.springframework.data.util.CloseableIterator。后者位于 spring-data-commons，
    // 是 spring-data-redis 的传递依赖。只声明 spring.data.redis 时，编译器解析
    // Cursor 这个类型还需要能读到它的父接口，否则会报
    // "Cannot find the class file for org.springframework.data.util.CloseableIterator"。
    //
    // 两个都是 required 而非 static：本模块在编译期直接用到了它们的类型。
    requires spring.data.redis;
    requires spring.data.commons;

    exports io.github.lucky845.basic.captcha;
    exports io.github.lucky845.basic.captcha.generator;
    exports io.github.lucky845.basic.captcha.properties;
    exports io.github.lucky845.basic.captcha.store;
}
