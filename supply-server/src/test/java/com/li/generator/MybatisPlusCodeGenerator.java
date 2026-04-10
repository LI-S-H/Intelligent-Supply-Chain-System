package com.li.generator;

import com.baomidou.mybatisplus.annotation.FieldFill;
import com.baomidou.mybatisplus.generator.FastAutoGenerator;
import com.baomidou.mybatisplus.generator.config.OutputFile;
import com.baomidou.mybatisplus.generator.config.rules.DateType;
import com.baomidou.mybatisplus.generator.engine.FreemarkerTemplateEngine;
import com.baomidou.mybatisplus.generator.fill.Column;

import java.util.HashMap;
import java.util.Map;

public class MybatisPlusCodeGenerator {

    private static final String URL = "jdbc:mysql://localhost:3306/supply-chain?useUnicode=true&characterEncoding=utf8&useSSL=false&serverTimezone=Asia/Shanghai";
    private static final String USERNAME = "root";
    private static final String PASSWORD = "123456";

    private static final String TABLE_NAME = "product_category";
    private static final String PACKAGE_NAME = "com.Li";

    private static final String PROJECT_PATH = "E:/Projects/Supply Chain/Intelligent Supply Chain System";
    private static final String POJO_MODULE_PATH = PROJECT_PATH + "/supply-pojo/src/main/java";
    private static final String SERVER_MODULE_PATH = PROJECT_PATH + "/supply-server/src/main/java";
    private static final String RESOURCES_PATH = PROJECT_PATH + "/supply-server/src/main/resources";
    /**
     * MyBatis-Plus 代码生成器主方法
     * 根据数据库表结构自动生成 Entity、Mapper、Service、Controller 等代码文件
     * 生成的文件分布：
     * - Entity 实体类生成到 supply-pojo 模块的 com.Li.entity 包下
     * - Mapper XML 文件生成到 supply-server 模块的 resources/mapper 目录下
     * - Mapper、Service、Controller 生成到 supply-server 模块对应的包下
     *
     * @param args 命令行参数（未使用）
     */

    public static void main(String[] args) {
        // 配置不同文件的输出路径
        Map<OutputFile, String> pathInfo = new HashMap<>();
        pathInfo.put(OutputFile.entity, POJO_MODULE_PATH );
        pathInfo.put(OutputFile.mapperXml, RESOURCES_PATH + "/mapper");

        // 创建并执行代码生成器
        FastAutoGenerator.create(URL, USERNAME, PASSWORD)
            .globalConfig(builder -> {
                builder
                    .author("Li")
                    .dateType(DateType.TIME_PACK)
                    .outputDir(SERVER_MODULE_PATH);
            })
            .packageConfig(builder -> {
                builder
                    .parent(PACKAGE_NAME)
                    .entity("entity")
                    .mapper("mapper")
                    .service("service")
                    .serviceImpl("service.Impl")
                    .controller("controller")
                    .pathInfo(pathInfo);
            })
            .strategyConfig(builder -> {
                builder
                    .addInclude(TABLE_NAME); // 需要生成代码的表名;

                // 配置实体类生成策略
                builder.entityBuilder()
                    .enableLombok()
                    .logicDeleteColumnName("del_flag")
                    .addTableFills(new Column("create_time", FieldFill.INSERT))
                    .addTableFills(new Column("update_time", FieldFill.INSERT_UPDATE));

                // 配置 Mapper 生成策略
                builder.mapperBuilder()
                    .enableMapperAnnotation()
                    .enableBaseResultMap()
                    .enableBaseColumnList();

                // 配置 Service 生成策略
                builder.serviceBuilder()
                    .formatServiceFileName("%sService");

                // 配置 Controller 生成策略
                builder.controllerBuilder()
                    .enableRestStyle();
            })
            .templateConfig(builder -> {
                // 使用默认模板（Freemarker）
            })
            .templateEngine(new FreemarkerTemplateEngine())
            .execute();
    }
}