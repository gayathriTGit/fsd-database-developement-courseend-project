package com.example.tomcat;

import org.apache.catalina.Context;
import org.apache.catalina.LifecycleException;
import org.apache.catalina.WebResourceRoot;
import org.apache.catalina.startup.Tomcat;
import org.apache.catalina.webresources.DirResourceSet;
import org.apache.catalina.webresources.StandardRoot;

import java.io.File;

public class TomcatLauncher {

    public static void main(String[] args) throws LifecycleException {

        // Initialize tomcat
        System.out.println("Initializing Tomcat Launcher");
        Tomcat tomcat = new Tomcat();

        // HTTP port
        int port = 8002;
        tomcat.setPort(port);
        tomcat.getConnector();
        System.out.println("Connector created at port " + port);

        // Deploy webapp fromsrc/main/webapp
        String webAppDir =new File("src/main/webapp").getAbsolutePath();
        String contextPath = "/JSP";
        Context ctx = tomcat.addWebapp(contextPath, webAppDir);

        // Mount your compiled classes into WEB-INF/classes
        WebResourceRoot resources =new StandardRoot(ctx);
        String classesDir = new File("target/classes").getAbsolutePath();
        resources.addPreResources(new DirResourceSet(resources,
                              "/WEB-INF/classes", // where to mount in the webapp
                                           classesDir,       // the real file system path
                                "/"));                       // all files under target/classes
        ctx.setResources(resources);

        // Start the tomcat server
        System.out.println("Tomcat server starting");
        tomcat.start();
        System.out.println("Tomcat started successfully. Visit http://localhost:" + port + contextPath + "/" );
        tomcat.getServer().await();


    }
}
