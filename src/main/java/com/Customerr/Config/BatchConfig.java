package com.Customerr.Config;


import com.Customerr.Entity.Cust;
import jakarta.persistence.EntityManagerFactory;
import org.springframework.batch.core.configuration.annotation.EnableBatchProcessing;
import org.springframework.batch.core.job.Job;
import org.springframework.batch.core.job.builder.JobBuilder;
import org.springframework.batch.core.job.parameters.RunIdIncrementer;
import org.springframework.batch.core.repository.JobRepository;
import org.springframework.batch.core.step.Step;
import org.springframework.batch.core.step.builder.StepBuilder;
import org.springframework.batch.infrastructure.item.ItemProcessor;
import org.springframework.batch.infrastructure.item.ItemReader;
import org.springframework.batch.infrastructure.item.ItemWriter;
import org.springframework.batch.infrastructure.item.database.BeanPropertyItemSqlParameterSourceProvider;
import org.springframework.batch.infrastructure.item.database.JdbcBatchItemWriter;
import org.springframework.batch.infrastructure.item.database.JpaItemWriter;
import org.springframework.batch.infrastructure.item.file.FlatFileItemReader;
import org.springframework.batch.infrastructure.item.file.builder.FlatFileItemReaderBuilder;
import org.springframework.batch.infrastructure.item.file.mapping.BeanWrapperFieldSetMapper;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.io.ClassPathResource;
import org.springframework.core.io.Resource;
import org.springframework.transaction.PlatformTransactionManager;

import javax.sql.DataSource;
import javax.xml.crypto.Data;

@Configuration
@EnableBatchProcessing
public class BatchConfig {


    @Bean
public FlatFileItemReader<Cust>itemReader(@Value("${app.input-file}") Resource resource){

    return new FlatFileItemReaderBuilder<Cust>()
            .name("customer")
            .resource(resource)
            .linesToSkip(1)
            .delimited()
            .names(new String[]{"id","first_name","last_name","email","plan_code"})
            .fieldSetMapper(new BeanWrapperFieldSetMapper<Cust>(){{
                setTargetType(Cust.class);
            }

            })
            .build();

      }


      @Bean
public ItemWriter<Cust>writer(DataSource dataSource){

    JdbcBatchItemWriter<Cust>writer=new JdbcBatchItemWriter<>();
    writer.setItemSqlParameterSourceProvider(new BeanPropertyItemSqlParameterSourceProvider<>());
    writer.setSql("INSERT INTO cust (id, first_name, last_name, email,plan_code) VALUES (:id, :first_name, :last_name, :email, :plan_code)");
    writer.setDataSource(dataSource);
    return writer;

}


@Bean
public Step step1(JobRepository jobRepository, PlatformTransactionManager transactionManager,FlatFileItemReader<Cust>reader,ItemWriter<Cust>writer){
    //int chunkSize = 10;
    return new StepBuilder("Step1",jobRepository)
            .<Cust,Cust>chunk(10)
            .reader(reader)
            .writer(writer)
            .build();
}


@Bean
public Job importUserJob(JobRepository jobRepository,Step step1){
    return new JobBuilder("imported",jobRepository)
            .incrementer(new RunIdIncrementer())
            .start(step1)
            .build();
}








    }


