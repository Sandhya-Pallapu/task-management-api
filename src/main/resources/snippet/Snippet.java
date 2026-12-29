package snippet;

public class Snippet {
	\/  ___)| |_)| | | | | || (_| |  ) ) ) )
	  '  |____| .__|_| |_|_| |_\__, | / / / /
	 =========|_|==============|___/=/_/_/_/
	
	 :: Spring Boot ::                (v4.2.1)
	
	2026-12-29T21:55:53.670+05:30  INFO 25220 --- [  restartedMain] c.t.Project.ProjectApplication           : Starting ProjectApplication using Java 25.0.4.1 with PID 25220 (C:\Users\sandh\OneDrive\Desktop\Projects\Project\target\classes started by sandh in C:\Users\sandh\OneDrive\Desktop\Projects\Project)
	2026-12-29T21:55:53.675+05:30  INFO 25220 --- [  restartedMain] c.t.Project.ProjectApplication           : No active profile set, falling back to 1 default profile: "default"
	2026-12-29T21:55:53.759+05:30  INFO 25220 --- [  restartedMain] .e.DevToolsPropertyDefaultsPostProcessor : Devtools property defaults active! Set 'spring.devtools.add-properties' to 'false' to disable
	2026-12-29T21:55:53.759+05:30  INFO 25220 --- [  restartedMain] .e.DevToolsPropertyDefaultsPostProcessor : For additional web related logging consider setting the 'logging.level.web' property to 'DEBUG'
	2026-12-29T21:55:54.871+05:30  INFO 25220 --- [  restartedMain] .s.d.r.c.RepositoryConfigurationDelegate : Bootstrapping Spring Data JPA repositories in DEFAULT mode.
	2026-12-29T21:55:54.993+05:30  INFO 25220 --- [  restartedMain] .s.d.r.c.RepositoryConfigurationDelegate : Finished Spring Data repository scanning in 110 ms. Found 2 JPA repository interfaces.
	2026-12-29T21:55:56.068+05:30  INFO 25220 --- [  restartedMain] o.s.boot.tomcat.TomcatWebServer          : Tomcat initialized with port 8081 (http)
	2026-12-29T21:55:56.097+05:30  INFO 25220 --- [  restartedMain] o.apache.catalina.core.StandardService   : Starting service [Tomcat]
	2026-12-29T21:55:56.097+05:30  INFO 25220 --- [  restartedMain] o.apache.catalina.core.StandardEngine    : Starting Servlet engine: [Apache Tomcat/11.0.30]
	2026-12-29T21:55:56.184+05:30  INFO 25220 --- [  restartedMain] b.w.c.s.WebApplicationContextInitializer : Root WebApplicationContext: initialization completed in 2424 ms
	2026-12-29T21:55:56.228+05:30 ERROR 25220 --- [  restartedMain] t.s.DeferredServletContainerInitializers : Error starting Tomcat context. Exception: org.springframework.beans.factory.UnsatisfiedDependencyException. Message: Error creating bean with name 'jwtAuthenticationFilter': Unsatisfied dependency expressed through field 'jwtTokenProvider': Error creating bean with name 'jwtTokenProvider': Injection of autowired dependencies failed
	2026-12-29T21:55:56.281+05:30  INFO 25220 --- [  restartedMain] o.apache.catalina.core.StandardService   : Stopping service [Tomcat]
	2026-12-29T21:55:56.301+05:30  WARN 25220 --- [  restartedMain] ConfigServletWebServerApplicationContext : Exception encountered during context initialization - cancelling refresh attempt: org.springframework.context.ApplicationContextException: Unable to start web server
	2026-12-29T21:55:56.310+05:30  INFO 25220 --- [  restartedMain] .s.b.a.l.ConditionEvaluationReportLogger : 
	
	Error starting ApplicationContext. To display the condition evaluation report re-run your application with 'debug' enabled.
	2026-12-29T21:55:56.333+05:30 ERROR 25220 --- [  restartedMain] o.s.boot.SpringApplication               : Application run failed
	
	org.springframework.context.ApplicationContextException: Unable to start web server
		at org.springframework.boot.web.server.servlet.context.ServletWebServerApplicationContext.onRefresh(ServletWebServerApplicationContext.java:156) ~[spring-boot-web-server-4.2.1.jar:4.2.1]
		at org.springframework.context.support.AbstractApplicationContext.refresh(AbstractApplicationContext.java:605) ~[spring-context-7.1.1.jar:7.1.1]
		at org.springframework.boot.web.server.servlet.context.ServletWebServerApplicationContext.refresh(ServletWebServerApplicationContext.java:132) ~[spring-boot-web-server-4.2.1.jar:4.2.1]
		at org.springframework.boot.SpringApplication.refresh(SpringApplication.java:743) ~[spring-boot-4.2.1.jar:4.2.1]
		at org.springframework.boot.SpringApplication.refreshContext(SpringApplication.java:432) ~[spring-boot-4.2.1.jar:4.2.1]
		at org.springframework.boot.SpringApplication.run(SpringApplication.java:310) ~[spring-boot-4.2.1.jar:4.2.1]
		at org.springframework.boot.SpringApplication.run(SpringApplication.java:1355) ~[spring-boot-4.2.1.jar:4.2.1]
		at org.springframework.boot.SpringApplication.run(SpringApplication.java:1344) ~[spring-boot-4.2.1.jar:4.2.1]
		at com.taskmangement.Project.ProjectApplication.main(ProjectApplication.java:12) ~[classes/:na]
		at java.base/jdk.internal.reflect.DirectMethodHandleAccessor.invoke(DirectMethodHandleAccessor.java:104) ~[na:na]
		at java.base/java.lang.reflect.Method.invoke(Method.java:565) ~[na:na]
		at org.springframework.boot.devtools.restart.RestartLauncher.run(RestartLauncher.java:41) ~[spring-boot-devtools-4.2.1.jar:4.2.1]
	Caused by: org.springframework.boot.web.server.WebServerException: Unable to start embedded Tomcat
		at org.springframework.boot.tomcat.TomcatWebServer.initialize(TomcatWebServer.java:139) ~[spring-boot-tomcat-4.2.1.jar:4.2.1]
		at org.springframework.boot.tomcat.TomcatWebServer.<init>(TomcatWebServer.java:99) ~[spring-boot-tomcat-4.2.1.jar:4.2.1]
		at org.springframework.boot.tomcat.servlet.TomcatServletWebServerFactory.getTomcatWebServer(TomcatServletWebServerFactory.java:418) ~[spring-boot-tomcat-4.2.1.jar:4.2.1]
		at org.springframework.boot.tomcat.servlet.TomcatServletWebServerFactory.getWebServer(TomcatServletWebServerFactory.java:156) ~[spring-boot-tomcat-4.2.1.jar:4.2.1]
		at org.springframework.boot.web.server.servlet.context.ServletWebServerApplicationContext.createWebServer(ServletWebServerApplicationContext.java:179) ~[spring-boot-web-server-4.2.1.jar:4.2.1]
		at org.springframework.boot.web.server.servlet.context.ServletWebServerApplicationContext.onRefresh(ServletWebServerApplicationContext.java:153) ~[spring-boot-web-server-4.2.1.jar:4.2.1]
		... 11 common frames omitted
	Caused by: org.springframework.beans.factory.UnsatisfiedDependencyException: Error creating bean with name 'jwtAuthenticationFilter': Unsatisfied dependency expressed through field 'jwtTokenProvider': Error creating bean with name 'jwtTokenProvider': Injection of autowired dependencies failed
		at org.springframework.beans.factory.annotation.AutowiredAnnotationBeanPostProcessor$AutowiredFieldElement.resolveFieldValue(AutowiredAnnotationBeanPostProcessor.java:756) ~[spring-beans-7.1.1.jar:7.1.1]
		at org.springframework.beans.factory.annotation.AutowiredAnnotationBeanPostProcessor$AutowiredFieldElement.inject(AutowiredAnnotationBeanPostProcessor.java:737) ~[spring-beans-7.1.1.jar:7.1.1]
		at org.springframework.beans.factory.annotation.InjectionMetadata.inject(InjectionMetadata.java:135) ~[spring-beans-7.1.1.jar:7.1.1]
		at org.springframework.beans.factory.annotation.AutowiredAnnotationBeanPostProcessor.postProcessProperties(AutowiredAnnotationBeanPostProcessor.java:482) ~[spring-beans-7.1.1.jar:7.1.1]
		at org.springframework.beans.factory.support.AbstractAutowireCapableBeanFactory.populateBean(AbstractAutowireCapableBeanFactory.java:1431) ~[spring-beans-7.1.1.jar:7.1.1]
		at org.springframework.beans.factory.support.AbstractAutowireCapableBeanFactory.doCreateBean(AbstractAutowireCapableBeanFactory.java:589) ~[spring-beans-7.1.1.jar:7.1.1]
		at org.springframework.beans.factory.support.AbstractAutowireCapableBeanFactory.createBean(AbstractAutowireCapableBeanFactory.java:512) ~[spring-beans-7.1.1.jar:7.1.1]
		at org.springframework.beans.factory.support.AbstractBeanFactory.lambda$doGetBean$0(AbstractBeanFactory.java:335) ~[spring-beans-7.1.1.jar:7.1.1]
		at org.springframework.beans.factory.support.DefaultSingletonBeanRegistry.getSingleton(DefaultSingletonBeanRegistry.java:360) ~[spring-beans-7.1.1.jar:7.1.1]
		at org.springframework.beans.factory.support.AbstractBeanFactory.doGetBean(AbstractBeanFactory.java:333) ~[spring-beans-7.1.1.jar:7.1.1]
		at org.springframework.beans.factory.support.AbstractBeanFactory.getBean(AbstractBeanFactory.java:192) ~[spring-beans-7.1.1.jar:7.1.1]
		at org.springframework.boot.web.servlet.ServletContextInitializerBeans.getOrderedBeansOfType(ServletContextInitializerBeans.java:220) ~[spring-boot-4.2.1.jar:4.2.1]
		at org.springframework.boot.web.servlet.ServletContextInitializerBeans.addAsRegistrationBean(ServletContextInitializerBeans.java:174) ~[spring-boot-4.2.1.jar:4.2.1]
		at org.springframework.boot.web.servlet.ServletContextInitializerBeans.addAsRegistrationBean(ServletContextInitializerBeans.java:169) ~[spring-boot-4.2.1.jar:4.2.1]
		at org.springframework.boot.web.servlet.ServletContextInitializerBeans.addAdaptableBeans(ServletContextInitializerBeans.java:154) ~[spring-boot-4.2.1.jar:4.2.1]
		at org.springframework.boot.web.servlet.ServletContextInitializerBeans.<init>(ServletContextInitializerBeans.java:86) ~[spring-boot-4.2.1.jar:4.2.1]
		at org.springframework.boot.web.context.servlet.WebApplicationContextInitializer.initialize(WebApplicationContextInitializer.java:42) ~[spring-boot-4.2.1.jar:4.2.1]
		at org.springframework.boot.tomcat.servlet.DeferredServletContainerInitializers.onStartup(DeferredServletContainerInitializers.java:44) ~[spring-boot-tomcat-4.2.1.jar:4.2.1]
		at org.apache.catalina.core.StandardContext.startInternal(StandardContext.java:4640) ~[tomcat-embed-core-11.0.30.jar:11.0.30]
		at org.apache.catalina.util.LifecycleBase.start(LifecycleBase.java:170) ~[tomcat-embed-core-11.0.30.jar:11.0.30]
		at org.apache.catalina.core.ContainerBase$StartChild.call(ContainerBase.java:1204) ~[tomcat-embed-core-11.0.30.jar:11.0.30]
		at org.apache.catalina.core.ContainerBase$StartChild.call(ContainerBase.java:1200) ~[tomcat-embed-core-11.0.30.jar:11.0.30]
		at java.base/java.util.concurrent.FutureTask.run(FutureTask.java:328) ~[na:na]
		at org.apache.tomcat.util.threads.InlineExecutorService.execute(InlineExecutorService.java:95) ~[tomcat-embed-core-11.0.30.jar:11.0.30]
		at java.base/java.util.concurrent.AbstractExecutorService.submit(AbstractExecutorService.java:149) ~[na:na]
		at org.apache.catalina.core.ContainerBase.startInternal(ContainerBase.java:732) ~[tomcat-embed-core-11.0.30.jar:11.0.30]
		at org.apache.catalina.core.StandardHost.startInternal(StandardHost.java:807) ~[tomcat-embed-core-11.0.30.jar:11.0.30]
		at org.apache.catalina.util.LifecycleBase.start(LifecycleBase.java:170) ~[tomcat-embed-core-11.0.30.jar:11.0.30]
		at org.apache.catalina.core.ContainerBase$StartChild.call(ContainerBase.java:1204) ~[tomcat-embed-core-11.0.30.jar:11.0.30]
		at org.apache.catalina.core.ContainerBase$StartChild.call(ContainerBase.java:1200) ~[tomcat-embed-core-11.0.30.jar:11.0.30]
		at java.base/java.util.concurrent.FutureTask.run(FutureTask.java:328) ~[na:na]
		at org.apache.tomcat.util.threads.InlineExecutorService.execute(InlineExecutorService.java:95) ~[tomcat-embed-core-11.0.30.jar:11.0.30]
		at java.base/java.util.concurrent.AbstractExecutorService.submit(AbstractExecutorService.java:149) ~[na:na]
		at org.apache.catalina.core.ContainerBase.startInternal(ContainerBase.java:732) ~[tomcat-embed-core-11.0.30.jar:11.0.30]
		at org.apache.catalina.core.StandardEngine.startInternal(StandardEngine.java:201) ~[tomcat-embed-core-11.0.30.jar:11.0.30]
		at org.apache.catalina.util.LifecycleBase.start(LifecycleBase.java:170) ~[tomcat-embed-core-11.0.30.jar:11.0.30]
		at org.apache.catalina.core.StandardService.startInternal(StandardService.java:433) ~[tomcat-embed-core-11.0.30.jar:11.0.30]
		at org.apache.catalina.util.LifecycleBase.start(LifecycleBase.java:170) ~[tomcat-embed-core-11.0.30.jar:11.0.30]
		at org.apache.catalina.core.StandardServer.startInternal(StandardServer.java:878) ~[tomcat-embed-core-11.0.30.jar:11.0.30]
		at org.apache.catalina.util.LifecycleBase.start(LifecycleBase.java:170) ~[tomcat-embed-core-11.0.30.jar:11.0.30]
		at org.apache.catalina.startup.Tomcat.start(Tomcat.java:468) ~[tomcat-embed-core-11.0.30.jar:11.0.30]
		at org.springframework.boot.tomcat.TomcatWebServer.initialize(TomcatWebServer.java:120) ~[spring-boot-tomcat-4.2.1.jar:4.2.1]
		... 16 common frames omitted
	Caused by: org.springframework.beans.factory.BeanCreationException: Error creating bean with name 'jwtTokenProvider': Injection of autowired dependencies failed
		at org.springframework.beans.factory.annotation.AutowiredAnnotationBeanPostProcessor.postProcessProperties(AutowiredAnnotationBeanPostProcessor.java:488) ~[spring-beans-7.1.1.jar:7.1.1]
		at org.springframework.beans.factory.support.AbstractAutowireCapableBeanFactory.populateBean(AbstractAutowireCapableBeanFactory.java:1431) ~[spring-beans-7.1.1.jar:7.1.1]
		at org.springframework.beans.factory.support.AbstractAutowireCapableBeanFactory.doCreateBean(AbstractAutowireCapableBeanFactory.java:589) ~[spring-beans-7.1.1.jar:7.1.1]
		at org.springframework.beans.factory.support.AbstractAutowireCapableBeanFactory.createBean(AbstractAutowireCapableBeanFactory.java:512) ~[spring-beans-7.1.1.jar:7.1.1]
		at org.springframework.beans.factory.support.AbstractBeanFactory.lambda$doGetBean$0(AbstractBeanFactory.java:335) ~[spring-beans-7.1.1.jar:7.1.1]
		at org.springframework.beans.factory.support.DefaultSingletonBeanRegistry.getSingleton(DefaultSingletonBeanRegistry.java:360) ~[spring-beans-7.1.1.jar:7.1.1]
		at org.springframework.beans.factory.support.AbstractBeanFactory.doGetBean(AbstractBeanFactory.java:333) ~[spring-beans-7.1.1.jar:7.1.1]
		at org.springframework.beans.factory.support.AbstractBeanFactory.getBean(AbstractBeanFactory.java:192) ~[spring-beans-7.1.1.jar:7.1.1]
		at org.springframework.beans.factory.support.DefaultListableBeanFactory.resolveBean(DefaultListableBeanFactory.java:1228) ~[spring-beans-7.1.1.jar:7.1.1]
		at org.springframework.beans.factory.support.DefaultListableBeanFactory.doResolveDependency(DefaultListableBeanFactory.java:1709) ~[spring-beans-7.1.1.jar:7.1.1]
		at org.springframework.beans.factory.support.DefaultListableBeanFactory.resolveDependency(DefaultListableBeanFactory.java:1656) ~[spring-beans-7.1.1.jar:7.1.1]
		at org.springframework.beans.factory.annotation.AutowiredAnnotationBeanPostProcessor$AutowiredFieldElement.resolveFieldValue(AutowiredAnnotationBeanPostProcessor.java:753) ~[spring-beans-7.1.1.jar:7.1.1]
		... 57 common frames omitted
	Caused by: org.springframework.util.PlaceholderResolutionException: Could not resolve placeholder 'jwt.secret' in value "${jwt.secret}"
		at org.springframework.util.PlaceholderResolutionException.withValue(PlaceholderResolutionException.java:70) ~[spring-core-7.1.1.jar:7.1.1]
		at org.springframework.util.PlaceholderParser$ParsedValue.resolve(PlaceholderParser.java:285) ~[spring-core-7.1.1.jar:7.1.1]
		at org.springframework.util.PlaceholderParser.replacePlaceholders(PlaceholderParser.java:118) ~[spring-core-7.1.1.jar:7.1.1]
		at org.springframework.util.PropertyPlaceholderHelper.replacePlaceholders(PropertyPlaceholderHelper.java:85) ~[spring-core-7.1.1.jar:7.1.1]
		at org.springframework.core.env.AbstractPropertyResolver.doResolvePlaceholders(AbstractPropertyResolver.java:275) ~[spring-core-7.1.1.jar:7.1.1]
		at org.springframework.core.env.AbstractPropertyResolver.resolveRequiredPlaceholders(AbstractPropertyResolver.java:246) ~[spring-core-7.1.1.jar:7.1.1]
		at org.springframework.context.support.PropertySourcesPlaceholderConfigurer.lambda$processProperties$0(PropertySourcesPlaceholderConfigurer.java:173) ~[spring-context-7.1.1.jar:7.1.1]
		at org.springframework.beans.factory.support.AbstractBeanFactory.resolveEmbeddedValue(AbstractBeanFactory.java:961) ~[spring-beans-7.1.1.jar:7.1.1]
		at org.springframework.beans.factory.support.DefaultListableBeanFactory.doResolveDependency(DefaultListableBeanFactory.java:1677) ~[spring-beans-7.1.1.jar:7.1.1]
		at org.springframework.beans.factory.support.DefaultListableBeanFactory.resolveDependency(DefaultListableBeanFactory.java:1656) ~[spring-beans-7.1.1.jar:7.1.1]
		at org.springframework.beans.factory.annotation.AutowiredAnnotationBeanPostProcessor$AutowiredFieldElement.resolveFieldValue(AutowiredAnnotationBeanPostProcessor.java:753) ~[spring-beans-7.1.1.jar:7.1.1]
		at org.springframework.beans.factory.annotation.AutowiredAnnotationBeanPostProcessor$AutowiredFieldElement.inject(AutowiredAnnotationBeanPostProcessor.java:737) ~[spring-beans-7.1.1.jar:7.1.1]
		at org.springframework.beans.factory.annotation.InjectionMetadata.inject(InjectionMetadata.java:135) ~[spring-beans-7.1.1.jar:7.1.1]
		at org.springframework.beans.factory.annotation.AutowiredAnnotationBeanPostProcessor.postProcessProperties(AutowiredAnnotationBeanPostProcessor.java:482) ~[spring-beans-7.1.1.jar:7.1.1]
		... 68 common frames omitted
	
	
}

