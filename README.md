项目打成可执行jar的几种方式

## 1. 传统java项目打成可执行jar
> 参考项目中的 **[non-maven](non-maven)** 模块项目。
### 1.1 创建传统 Java 项目

1.  打开 IDEA → New Project ,

2. 选择 Java → Project SDK ,

3. 不选择 Maven 或 Gradle，直接创建普通 Java 项目。

### 1.2 配置编译输出目录（out）

1. 打开 File → Project Structure → Modules

2. 选择你的模块 → Paths

3. 选择 Inherit project compile output path 为取消

4. 设置：
  - Compiler output → out/classes（比如在项目的目录下创建 out/classes）
  - Test output → out/test-classes

> IDEA 会在你点击 Build → Build Project 时，把 .class 文件编译到这里

### 1.3 配置资源文件
默认 resources/ 目录需要标记为 Resources Root

1. 右键目录 → Mark Directory as → Resources Root

2. 编译时会把资源复制到 out/classes 中

### 1.4 生成可执行 Jar

1. File → Project Structure → Artifacts → + → JAR → From modules with dependencies

2. 选择模块和主类，例如 com.example.NoMavenMain

3. 输出目录设置为 out/NonMaven.jar

4. 点击 Build → Build Artifacts → NonMaven.jar → Build

> IDEA 会自动把 build/classes 和依赖 Jar 打包成可执行 Jar。


### 1.5 总结

> - Jar 打包：主要通过 Artifacts，指定主类和输出目录。
> - 打包完成的jar文件，执行java -jar 命令测试即可。

> * 1.4步也可以替换成手工执行命令， 这个方式在项目的目录下执行
> * jar cfe out/MyProject.jar com.example.NoMavenMain -C out/classes .
> * 它会把classes下编译完成的源码、依赖jar、配置文件，一起打到jar包，
> * 如果项目没有编译，则打包未成功。


## 2. maven项目

### 2.1  maven-jar-plugin + 外部依赖
> 参考 [maven-thin](maven-thin) 项目 
  - 用maven-dependency-plugin:copy-dependencies 复制依赖lib
  - 用 maven-jar-plugin 打包你自己的 class，生成 JAR

### 2.2 maven-assembly-plugin
> 参考 [maven-assembly](maven-assembly) 项目
  - 把依赖一起打进 jar，得到一个大 JAR（uber-jar/fat-jar）
  - 生成 xxx-jar-with-dependencies.jar, 使用`java -jar ` 直接运行
  - 生成的 xxx.jar 不可运行

### 2.3 maven-shade-plugin
> 参考 [maven-shade](maven-shade) 项目
  - 与 [maven-assembly](maven-assembly) 相比，shade 会重新打包 class，避免依赖冲突
  - 解决了依赖冲突复杂问题，其他跟 [maven-assembly](maven-assembly) 相似

### 2.4 spring-boot-maven-plugin
> 参考 [spring-boot-maven](spring-boot-maven) 项目
  - 用spring官方插件自动打可执行 JAR
  - 生成的 JAR 内置依赖、Manifest、loader，可以直接运行
