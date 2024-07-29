package com.netease.game_quiz.config;

import org.apache.commons.dbcp2.BasicDataSource;
import org.apache.ibatis.logging.slf4j.Slf4jImpl;
import org.apache.ibatis.session.AutoMappingBehavior;
import org.mybatis.spring.SqlSessionFactoryBean;
import org.mybatis.spring.annotation.MapperScan;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;
import org.springframework.core.io.support.PathMatchingResourcePatternResolver;
import org.springframework.core.io.support.ResourcePatternResolver;
import org.springframework.jdbc.datasource.DataSourceTransactionManager;
import org.springframework.transaction.PlatformTransactionManager;

import javax.sql.DataSource;
import java.io.IOException;

@Configuration
@MapperScan(basePackages = "com.netease.game_quiz.repository.mapper", sqlSessionFactoryRef = "defaultSqlSessionFactoryBean")
public class MysqlConfiguration {

    public static final Logger logger = LoggerFactory.getLogger(MysqlConfiguration.class);

    @Autowired
    private MysqlProperties properties;

    @Primary
    @Bean(name = "defaultDataSource")
    public DataSource defaultDataSource() {
        BasicDataSource dataSource = new BasicDataSource();
        dataSource.setDriverClassName(properties.getDriver());
        dataSource.setUrl(properties.getUrl());
        dataSource.setUsername(properties.getUsername());
        dataSource.setPassword(properties.getPassword());
        dataSource.setInitialSize(10);
        dataSource.setMaxTotal(30);
        dataSource.setMaxIdle(5);
        dataSource.setMinIdle(1);
        dataSource.setDefaultAutoCommit(properties.isDefaultAutoCommit());
        dataSource.setPoolPreparedStatements(properties.isPoolPreparedStatements());
        dataSource.setValidationQuery(properties.getValidationQuery());
        dataSource.setTestOnBorrow(properties.isTestOnBorrow());
        dataSource.setTestWhileIdle(properties.isTestWhileIdle());
        dataSource.setTestOnReturn(properties.isTestWhileReturn());
        return dataSource;
    }

    @Primary
    @Bean(name = "defaultSqlSessionFactoryBean")
    public SqlSessionFactoryBean defaultSqlSessionFactoryBean(@Qualifier("defaultDataSource") DataSource defaultDataSource) {
        SqlSessionFactoryBean sqlSessionFactoryBean = new SqlSessionFactoryBean();
        ResourcePatternResolver resolver = new PathMatchingResourcePatternResolver();
        try {
            sqlSessionFactoryBean.setMapperLocations(resolver.getResources("classpath:config/mapper/*.xml"));
        } catch (IOException e) {
            logger.error("Load mybatis mapper error", e);
        }
        sqlSessionFactoryBean.setTypeAliasesPackage("com.netease.ys.sourcecode.entity.mysql");
        sqlSessionFactoryBean.setDataSource(defaultDataSource);

        org.apache.ibatis.session.Configuration conf = new org.apache.ibatis.session.Configuration();
        conf.setUseGeneratedKeys(true);

        conf.setCacheEnabled(false);
        conf.setLogImpl(Slf4jImpl.class);
        conf.setAutoMappingBehavior(AutoMappingBehavior.PARTIAL);
        conf.setMapUnderscoreToCamelCase(true);
        conf.setUseGeneratedKeys(true);
        conf.setDefaultStatementTimeout(30);// TODO: 这里控制查询超时30秒
        conf.setDefaultFetchSize(100);
        sqlSessionFactoryBean.setConfiguration(conf);
        return sqlSessionFactoryBean;
    }

    @Primary
    @Bean("defaultPlatformTransactionManager")
    public PlatformTransactionManager transactionManager(@Qualifier("defaultDataSource") DataSource defaultDataSource) {
        return new DataSourceTransactionManager(defaultDataSource);
    }
}
