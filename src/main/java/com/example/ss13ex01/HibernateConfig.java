package com.example.ss13ex01;

import org.hibernate.SessionFactory;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.orm.jpa.hibernate.HibernateTransactionManager;
import org.springframework.orm.jpa.hibernate.LocalSessionFactoryBean;

import javax.sql.DataSource;
import java.util.Properties;

@Configuration
public class HibernateConfig {

    // DataSource cung cấp các thông tin như url, username, password
    @Bean
    public LocalSessionFactoryBean sessionFactory(DataSource dataSource){
        LocalSessionFactoryBean sessionFactory = new LocalSessionFactoryBean();

        // Thông tin kết nối đến database
        sessionFactory.setDataSource(dataSource);

        // Qúet các thực thể khởi tạo bảng sang database
        sessionFactory.setPackagesToScan("com.example.ss13.model");

        // Cấu hình thông só về hibernate dialect, show_sql, ddl.auto
        Properties properties = new Properties();
        properties.put("hibernate.dialect","org.hibernate.dialect.MySQL8Dialect");
        properties.put("hibernate.show_sql",true);
        properties.put("hibernate.format_sql",true);
        properties.put("hibernate.hbm2ddl.auto","update");

        // Thêm các thông số vào sessionFactory
        sessionFactory.setHibernateProperties(properties);

        // trả về đối tượng
        return sessionFactory;
    }

    @Bean
    public HibernateTransactionManager transactionManager(SessionFactory sessionFactory){
        return new HibernateTransactionManager(sessionFactory);
    }
}
