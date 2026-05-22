```java
package com.acme.fineract.loan.job;


import static org.mockito.Mockito.*;
import static org.mockito.ArgumentMatchers.*;
import org.mockito.Mock;
import org.mockito.InjectMocks;
import com.acme.fineract.loan.job.model.AcmeJobName;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.batch.core.Job;
import org.springframework.batch.core.JobRepository;
import org.springframework.batch.core.Step;
import org.springframework.batch.core.StepBuilder;
import org.springframework.batch.core.job.builder.JobBuilder;
import org.springframework.batch.core.launch.support.RunIdIncrementer;
import org.springframework.batch.core.repository.JobRepository;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.transaction.PlatformTransactionManager;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class AcmeNoopJobConfigurationTest {

    @Mock
    private JobRepository jobRepository;

    @Mock
    private PlatformTransactionManager transactionManager;

    @Mock
    private AcmeNoopJobTasklet tasklet;

    @InjectMocks
    private AcmeNoopJobConfiguration acmeNoopJobConfiguration;

    @BeforeEach
    public void setup() {
        when(jobRepository.getJobInstance(any())).thenReturn(null);
    }

    @Test
    public void testAcmeNoopJobStep() {
        // Test with valid inputs
        Step step = acmeNoopJobConfiguration.acmeNoopJobStep();
        assertThat(step.getName()).isEqualTo(AcmeJobName.ACME_NOOP_JOB.name());
        assertThat(step.getTasklet()).isSameAs(tasklet);

        // Test with null jobRepository
        when(jobRepository.getJobInstance(any())).thenReturn(null);
        assertThrows(NullPointerException.class, () -> acmeNoopJobConfiguration.acmeNoopJobStep());
    }

    @Test
    public void testAcmeNoopJob() {
        // Test with valid inputs
        Job job = acmeNoopJobConfiguration.acmeNoopJob();
        assertThat(job.getName()).isEqualTo(AcmeJobName.ACME_NOOP_JOB.name());
        assertThat(job.getStepNames()).containsOnly(acmeNoopJobConfiguration.acmeNoopJobStep().getName());

        // Test with null jobRepository
        when(jobRepository.getJobInstance(any())).thenReturn(null);
        assertThrows(NullPointerException.class, () -> acmeNoopJobConfiguration.acmeNoopJob());
    }
}
```