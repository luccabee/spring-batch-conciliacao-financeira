package br.com.finrecon.job;

import br.com.finrecon.domain.Transacao;
import br.com.finrecon.repository.TransacaoRepository;
import org.springframework.batch.core.Job;
import org.springframework.batch.core.Step;
import org.springframework.batch.core.job.builder.JobBuilder;
import org.springframework.batch.core.repository.JobRepository;
import org.springframework.batch.core.step.builder.StepBuilder;
import org.springframework.batch.item.ItemProcessor;
import org.springframework.batch.item.ItemReader;
import org.springframework.batch.item.ItemWriter;
import org.springframework.batch.item.data.RepositoryItemWriter;
import org.springframework.batch.item.data.builder.RepositoryItemWriterBuilder;
import org.springframework.batch.item.file.FlatFileItemReader;
import org.springframework.batch.item.file.builder.FlatFileItemReaderBuilder;
import org.springframework.batch.item.file.mapping.BeanWrapperFieldSetMapper; // Novo Import
import org.springframework.batch.item.file.mapping.DefaultLineMapper; // Novo Import
import org.springframework.batch.item.file.transform.DelimitedLineTokenizer; // Novo Import
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.transaction.PlatformTransactionManager;
import org.springframework.core.io.ClassPathResource;

@Configuration
public class BatchConfig {

    // 1A. MAPEADOR EXPLÍCITO: Configura como as colunas do CSV viram campos do Java (resolve o erro de tipo)
    @Bean
    public DefaultLineMapper<Transacao> lineMapper() {
        DefaultLineMapper<Transacao> lineMapper = new DefaultLineMapper<>();

        // 1A.1 TOKENIZER: Divide a linha do CSV por vírgulas e dá nome às colunas
        DelimitedLineTokenizer tokenizer = new DelimitedLineTokenizer();
        tokenizer.setNames(new String[]{"id", "tipo", "data", "valor", "cpf", "descricao"});

        // 1A.2 FIELD SET MAPPER: Converte as Strings tokenizadas para o tipo da classe Transacao (Long, Double, etc.)
        BeanWrapperFieldSetMapper<Transacao> fieldSetMapper = new BeanWrapperFieldSetMapper<>();
        fieldSetMapper.setTargetType(Transacao.class);

        lineMapper.setLineTokenizer(tokenizer);
        lineMapper.setFieldSetMapper(fieldSetMapper);

        return lineMapper;
    }

    // 1B. READER: Lê o arquivo CSV usando o mapeador explícito
    @Bean
    public FlatFileItemReader<Transacao> reader(DefaultLineMapper<Transacao> lineMapper) {
        return new FlatFileItemReaderBuilder<Transacao>()
                .name("transacaoItemReader")
                .resource(new ClassPathResource("transacoes.csv"))
                .linesToSkip(1) // Pula o cabeçalho
                .lineMapper(lineMapper) // Usa o novo LineMapper para resolver o erro de conversão
                .build();
    }

    // 2. PROCESSOR: Aplica a lógica de negócio (categorização)
    @Bean
    public ItemProcessor<Transacao, Transacao> processor() {
        return new TransacaoProcessor();
    }

    // 3. WRITER: Salva no Banco de Dados
    @Bean
    public RepositoryItemWriter<Transacao> writer(TransacaoRepository repository) {
        return new RepositoryItemWriterBuilder<Transacao>()
                .repository(repository)
                .methodName("save")
                .build();
    }

    // 4. STEP: O passo que conecta tudo
    @Bean
    public Step step(JobRepository jobRepository, PlatformTransactionManager transactionManager,
                     ItemReader<Transacao> reader, ItemProcessor<Transacao, Transacao> processor, ItemWriter<Transacao> writer) {
        return new StepBuilder("step-conciliacao", jobRepository)
                .<Transacao, Transacao>chunk(1000, transactionManager)
                .reader(reader)
                .processor(processor)
                .writer(writer)
                .build();
    }

    // 5. JOB: O trabalho final
    @Bean
    public Job job(JobRepository jobRepository, Step step) {
        return new JobBuilder("job-conciliacao", jobRepository)
                .start(step)
                .build();
    }
}