package com.leonardo.socialmedia.infrastructure;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import software.amazon.awssdk.auth.credentials.AwsBasicCredentials;
import software.amazon.awssdk.auth.credentials.AwsCredentials;
import software.amazon.awssdk.auth.credentials.AwsCredentialsProvider;
import software.amazon.awssdk.auth.credentials.StaticCredentialsProvider;
import software.amazon.awssdk.identity.spi.AwsCredentialsIdentity;
import software.amazon.awssdk.regions.Region;
import software.amazon.awssdk.services.s3.S3Client;
//
//@Configuration
//public class AWSConfig {
//
//    @Value("${spring.aws.access_key}")
//    String accessKey;
//
//    @Value("${spring.aws.secret_key}")
//    String secretKey;
//
//    @Bean
//    S3Client s3Client() {
//        AwsCredentials credentials = AwsBasicCredentials.create(accessKey, secretKey);
//
//        return S3Client.builder()
//                .region(Region.US_EAST_2)
//                .credentialsProvider(
//                        StaticCredentialsProvider.create(credentials)
//                )
//                .build();
//    }
//}
