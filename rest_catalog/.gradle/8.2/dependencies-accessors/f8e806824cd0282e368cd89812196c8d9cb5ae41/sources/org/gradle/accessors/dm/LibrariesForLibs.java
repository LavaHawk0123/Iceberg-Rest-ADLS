package org.gradle.accessors.dm;

import org.gradle.api.NonNullApi;
import org.gradle.api.artifacts.MinimalExternalModuleDependency;
import org.gradle.plugin.use.PluginDependency;
import org.gradle.api.artifacts.ExternalModuleDependencyBundle;
import org.gradle.api.artifacts.MutableVersionConstraint;
import org.gradle.api.provider.Provider;
import org.gradle.api.model.ObjectFactory;
import org.gradle.api.provider.ProviderFactory;
import org.gradle.api.internal.catalog.AbstractExternalDependencyFactory;
import org.gradle.api.internal.catalog.DefaultVersionCatalog;
import java.util.Map;
import org.gradle.api.internal.attributes.ImmutableAttributesFactory;
import org.gradle.api.internal.artifacts.dsl.CapabilityNotationParser;
import javax.inject.Inject;

/**
 * A catalog of dependencies accessible via the `libs` extension.
 */
@NonNullApi
public class LibrariesForLibs extends AbstractExternalDependencyFactory {

    private final AbstractExternalDependencyFactory owner = this;
    private final AirliftLibraryAccessors laccForAirliftLibraryAccessors = new AirliftLibraryAccessors(owner);
    private final AliyunLibraryAccessors laccForAliyunLibraryAccessors = new AliyunLibraryAccessors(owner);
    private final AwsLibraryAccessors laccForAwsLibraryAccessors = new AwsLibraryAccessors(owner);
    private final AzureLibraryAccessors laccForAzureLibraryAccessors = new AzureLibraryAccessors(owner);
    private final CommonsLibraryAccessors laccForCommonsLibraryAccessors = new CommonsLibraryAccessors(owner);
    private final ConcurrentLibraryAccessors laccForConcurrentLibraryAccessors = new ConcurrentLibraryAccessors(owner);
    private final CuratorLibraryAccessors laccForCuratorLibraryAccessors = new CuratorLibraryAccessors(owner);
    private final DatanucleusLibraryAccessors laccForDatanucleusLibraryAccessors = new DatanucleusLibraryAccessors(owner);
    private final GoogleLibraryAccessors laccForGoogleLibraryAccessors = new GoogleLibraryAccessors(owner);
    private final Hadoop2LibraryAccessors laccForHadoop2LibraryAccessors = new Hadoop2LibraryAccessors(owner);
    private final Hadoop3LibraryAccessors laccForHadoop3LibraryAccessors = new Hadoop3LibraryAccessors(owner);
    private final Hive2LibraryAccessors laccForHive2LibraryAccessors = new Hive2LibraryAccessors(owner);
    private final HtraceLibraryAccessors laccForHtraceLibraryAccessors = new HtraceLibraryAccessors(owner);
    private final IcebergLibraryAccessors laccForIcebergLibraryAccessors = new IcebergLibraryAccessors(owner);
    private final ImmutablesLibraryAccessors laccForImmutablesLibraryAccessors = new ImmutablesLibraryAccessors(owner);
    private final JacksonLibraryAccessors laccForJacksonLibraryAccessors = new JacksonLibraryAccessors(owner);
    private final JakartaLibraryAccessors laccForJakartaLibraryAccessors = new JakartaLibraryAccessors(owner);
    private final JavaxLibraryAccessors laccForJavaxLibraryAccessors = new JavaxLibraryAccessors(owner);
    private final JerseyLibraryAccessors laccForJerseyLibraryAccessors = new JerseyLibraryAccessors(owner);
    private final JettyLibraryAccessors laccForJettyLibraryAccessors = new JettyLibraryAccessors(owner);
    private final JlineLibraryAccessors laccForJlineLibraryAccessors = new JlineLibraryAccessors(owner);
    private final JoddLibraryAccessors laccForJoddLibraryAccessors = new JoddLibraryAccessors(owner);
    private final JunitLibraryAccessors laccForJunitLibraryAccessors = new JunitLibraryAccessors(owner);
    private final JwtLibraryAccessors laccForJwtLibraryAccessors = new JwtLibraryAccessors(owner);
    private final KafkaLibraryAccessors laccForKafkaLibraryAccessors = new KafkaLibraryAccessors(owner);
    private final KerbyLibraryAccessors laccForKerbyLibraryAccessors = new KerbyLibraryAccessors(owner);
    private final Log4jLibraryAccessors laccForLog4jLibraryAccessors = new Log4jLibraryAccessors(owner);
    private final MetricsLibraryAccessors laccForMetricsLibraryAccessors = new MetricsLibraryAccessors(owner);
    private final MicrometerLibraryAccessors laccForMicrometerLibraryAccessors = new MicrometerLibraryAccessors(owner);
    private final MockitoLibraryAccessors laccForMockitoLibraryAccessors = new MockitoLibraryAccessors(owner);
    private final MockserverLibraryAccessors laccForMockserverLibraryAccessors = new MockserverLibraryAccessors(owner);
    private final MysqlLibraryAccessors laccForMysqlLibraryAccessors = new MysqlLibraryAccessors(owner);
    private final NimbusLibraryAccessors laccForNimbusLibraryAccessors = new NimbusLibraryAccessors(owner);
    private final Okhttp3LibraryAccessors laccForOkhttp3LibraryAccessors = new Okhttp3LibraryAccessors(owner);
    private final OpenlineageLibraryAccessors laccForOpenlineageLibraryAccessors = new OpenlineageLibraryAccessors(owner);
    private final PaimonLibraryAccessors laccForPaimonLibraryAccessors = new PaimonLibraryAccessors(owner);
    private final PostgresqlLibraryAccessors laccForPostgresqlLibraryAccessors = new PostgresqlLibraryAccessors(owner);
    private final PrometheusLibraryAccessors laccForPrometheusLibraryAccessors = new PrometheusLibraryAccessors(owner);
    private final RangerLibraryAccessors laccForRangerLibraryAccessors = new RangerLibraryAccessors(owner);
    private final ReactorLibraryAccessors laccForReactorLibraryAccessors = new ReactorLibraryAccessors(owner);
    private final Slf4jLibraryAccessors laccForSlf4jLibraryAccessors = new Slf4jLibraryAccessors(owner);
    private final SqliteLibraryAccessors laccForSqliteLibraryAccessors = new SqliteLibraryAccessors(owner);
    private final SunLibraryAccessors laccForSunLibraryAccessors = new SunLibraryAccessors(owner);
    private final TestcontainersLibraryAccessors laccForTestcontainersLibraryAccessors = new TestcontainersLibraryAccessors(owner);
    private final TrinoLibraryAccessors laccForTrinoLibraryAccessors = new TrinoLibraryAccessors(owner);
    private final WoodstoxLibraryAccessors laccForWoodstoxLibraryAccessors = new WoodstoxLibraryAccessors(owner);
    private final VersionAccessors vaccForVersionAccessors = new VersionAccessors(providers, config);
    private final BundleAccessors baccForBundleAccessors = new BundleAccessors(objects, providers, config, attributesFactory, capabilityNotationParser);
    private final PluginAccessors paccForPluginAccessors = new PluginAccessors(providers, config);

    @Inject
    public LibrariesForLibs(DefaultVersionCatalog config, ProviderFactory providers, ObjectFactory objects, ImmutableAttributesFactory attributesFactory, CapabilityNotationParser capabilityNotationParser) {
        super(config, providers, objects, attributesFactory, capabilityNotationParser);
    }

        /**
         * Creates a dependency provider for awaitility (org.awaitility:awaitility)
         * This dependency was declared in catalog libs.versions.toml
         */
        public Provider<MinimalExternalModuleDependency> getAwaitility() {
            return create("awaitility");
    }

        /**
         * Creates a dependency provider for caffeine (com.github.ben-manes.caffeine:caffeine)
         * This dependency was declared in catalog libs.versions.toml
         */
        public Provider<MinimalExternalModuleDependency> getCaffeine() {
            return create("caffeine");
    }

        /**
         * Creates a dependency provider for cglib (cglib:cglib)
         * This dependency was declared in catalog libs.versions.toml
         */
        public Provider<MinimalExternalModuleDependency> getCglib() {
            return create("cglib");
    }

        /**
         * Creates a dependency provider for derby (org.apache.derby:derby)
         * This dependency was declared in catalog libs.versions.toml
         */
        public Provider<MinimalExternalModuleDependency> getDerby() {
            return create("derby");
    }

        /**
         * Creates a dependency provider for flinkjdbc (org.apache.flink:flink-connector-jdbc)
         * This dependency was declared in catalog libs.versions.toml
         */
        public Provider<MinimalExternalModuleDependency> getFlinkjdbc() {
            return create("flinkjdbc");
    }

        /**
         * Creates a dependency provider for guava (com.google.guava:guava)
         * This dependency was declared in catalog libs.versions.toml
         */
        public Provider<MinimalExternalModuleDependency> getGuava() {
            return create("guava");
    }

        /**
         * Creates a dependency provider for h2db (com.h2database:h2)
         * This dependency was declared in catalog libs.versions.toml
         */
        public Provider<MinimalExternalModuleDependency> getH2db() {
            return create("h2db");
    }

        /**
         * Creates a dependency provider for httpclient (org.apache.httpcomponents:httpclient)
         * This dependency was declared in catalog libs.versions.toml
         */
        public Provider<MinimalExternalModuleDependency> getHttpclient() {
            return create("httpclient");
    }

        /**
         * Creates a dependency provider for httpclient5 (org.apache.httpcomponents.client5:httpclient5)
         * This dependency was declared in catalog libs.versions.toml
         */
        public Provider<MinimalExternalModuleDependency> getHttpclient5() {
            return create("httpclient5");
    }

        /**
         * Creates a dependency provider for httpcore5 (org.apache.httpcomponents.core5:httpcore5)
         * This dependency was declared in catalog libs.versions.toml
         */
        public Provider<MinimalExternalModuleDependency> getHttpcore5() {
            return create("httpcore5");
    }

        /**
         * Creates a dependency provider for jcasbin (org.casbin:jcasbin)
         * This dependency was declared in catalog libs.versions.toml
         */
        public Provider<MinimalExternalModuleDependency> getJcasbin() {
            return create("jcasbin");
    }

        /**
         * Creates a dependency provider for jettison (org.codehaus.jettison:jettison)
         * This dependency was declared in catalog libs.versions.toml
         */
        public Provider<MinimalExternalModuleDependency> getJettison() {
            return create("jettison");
    }

        /**
         * Creates a dependency provider for lance (com.lancedb:lance-core)
         * This dependency was declared in catalog libs.versions.toml
         */
        public Provider<MinimalExternalModuleDependency> getLance() {
            return create("lance");
    }

        /**
         * Creates a dependency provider for lombok (org.projectlombok:lombok)
         * This dependency was declared in catalog libs.versions.toml
         */
        public Provider<MinimalExternalModuleDependency> getLombok() {
            return create("lombok");
    }

        /**
         * Creates a dependency provider for mail (javax.mail:mail)
         * This dependency was declared in catalog libs.versions.toml
         */
        public Provider<MinimalExternalModuleDependency> getMail() {
            return create("mail");
    }

        /**
         * Creates a dependency provider for minikdc (org.apache.hadoop:hadoop-minikdc)
         * This dependency was declared in catalog libs.versions.toml
         */
        public Provider<MinimalExternalModuleDependency> getMinikdc() {
            return create("minikdc");
    }

        /**
         * Creates a dependency provider for mybatis (org.mybatis:mybatis)
         * This dependency was declared in catalog libs.versions.toml
         */
        public Provider<MinimalExternalModuleDependency> getMybatis() {
            return create("mybatis");
    }

        /**
         * Creates a dependency provider for ognl (ognl:ognl)
         * This dependency was declared in catalog libs.versions.toml
         */
        public Provider<MinimalExternalModuleDependency> getOgnl() {
            return create("ognl");
    }

        /**
         * Creates a dependency provider for opencsv (net.sf.opencsv:opencsv)
         * This dependency was declared in catalog libs.versions.toml
         */
        public Provider<MinimalExternalModuleDependency> getOpencsv() {
            return create("opencsv");
    }

        /**
         * Creates a dependency provider for rauschig (org.rauschig:jarchivelib)
         * This dependency was declared in catalog libs.versions.toml
         */
        public Provider<MinimalExternalModuleDependency> getRauschig() {
            return create("rauschig");
    }

        /**
         * Creates a dependency provider for rome (rome:rome)
         * This dependency was declared in catalog libs.versions.toml
         */
        public Provider<MinimalExternalModuleDependency> getRome() {
            return create("rome");
    }

        /**
         * Creates a dependency provider for selenium (org.seleniumhq.selenium:selenium-java)
         * This dependency was declared in catalog libs.versions.toml
         */
        public Provider<MinimalExternalModuleDependency> getSelenium() {
            return create("selenium");
    }

        /**
         * Creates a dependency provider for servlet (javax.servlet:javax.servlet-api)
         * This dependency was declared in catalog libs.versions.toml
         */
        public Provider<MinimalExternalModuleDependency> getServlet() {
            return create("servlet");
    }

        /**
         * Creates a dependency provider for thrift (org.apache.thrift:libthrift)
         * This dependency was declared in catalog libs.versions.toml
         */
        public Provider<MinimalExternalModuleDependency> getThrift() {
            return create("thrift");
    }

    /**
     * Returns the group of libraries at airlift
     */
    public AirliftLibraryAccessors getAirlift() {
        return laccForAirliftLibraryAccessors;
    }

    /**
     * Returns the group of libraries at aliyun
     */
    public AliyunLibraryAccessors getAliyun() {
        return laccForAliyunLibraryAccessors;
    }

    /**
     * Returns the group of libraries at aws
     */
    public AwsLibraryAccessors getAws() {
        return laccForAwsLibraryAccessors;
    }

    /**
     * Returns the group of libraries at azure
     */
    public AzureLibraryAccessors getAzure() {
        return laccForAzureLibraryAccessors;
    }

    /**
     * Returns the group of libraries at commons
     */
    public CommonsLibraryAccessors getCommons() {
        return laccForCommonsLibraryAccessors;
    }

    /**
     * Returns the group of libraries at concurrent
     */
    public ConcurrentLibraryAccessors getConcurrent() {
        return laccForConcurrentLibraryAccessors;
    }

    /**
     * Returns the group of libraries at curator
     */
    public CuratorLibraryAccessors getCurator() {
        return laccForCuratorLibraryAccessors;
    }

    /**
     * Returns the group of libraries at datanucleus
     */
    public DatanucleusLibraryAccessors getDatanucleus() {
        return laccForDatanucleusLibraryAccessors;
    }

    /**
     * Returns the group of libraries at google
     */
    public GoogleLibraryAccessors getGoogle() {
        return laccForGoogleLibraryAccessors;
    }

    /**
     * Returns the group of libraries at hadoop2
     */
    public Hadoop2LibraryAccessors getHadoop2() {
        return laccForHadoop2LibraryAccessors;
    }

    /**
     * Returns the group of libraries at hadoop3
     */
    public Hadoop3LibraryAccessors getHadoop3() {
        return laccForHadoop3LibraryAccessors;
    }

    /**
     * Returns the group of libraries at hive2
     */
    public Hive2LibraryAccessors getHive2() {
        return laccForHive2LibraryAccessors;
    }

    /**
     * Returns the group of libraries at htrace
     */
    public HtraceLibraryAccessors getHtrace() {
        return laccForHtraceLibraryAccessors;
    }

    /**
     * Returns the group of libraries at iceberg
     */
    public IcebergLibraryAccessors getIceberg() {
        return laccForIcebergLibraryAccessors;
    }

    /**
     * Returns the group of libraries at immutables
     */
    public ImmutablesLibraryAccessors getImmutables() {
        return laccForImmutablesLibraryAccessors;
    }

    /**
     * Returns the group of libraries at jackson
     */
    public JacksonLibraryAccessors getJackson() {
        return laccForJacksonLibraryAccessors;
    }

    /**
     * Returns the group of libraries at jakarta
     */
    public JakartaLibraryAccessors getJakarta() {
        return laccForJakartaLibraryAccessors;
    }

    /**
     * Returns the group of libraries at javax
     */
    public JavaxLibraryAccessors getJavax() {
        return laccForJavaxLibraryAccessors;
    }

    /**
     * Returns the group of libraries at jersey
     */
    public JerseyLibraryAccessors getJersey() {
        return laccForJerseyLibraryAccessors;
    }

    /**
     * Returns the group of libraries at jetty
     */
    public JettyLibraryAccessors getJetty() {
        return laccForJettyLibraryAccessors;
    }

    /**
     * Returns the group of libraries at jline
     */
    public JlineLibraryAccessors getJline() {
        return laccForJlineLibraryAccessors;
    }

    /**
     * Returns the group of libraries at jodd
     */
    public JoddLibraryAccessors getJodd() {
        return laccForJoddLibraryAccessors;
    }

    /**
     * Returns the group of libraries at junit
     */
    public JunitLibraryAccessors getJunit() {
        return laccForJunitLibraryAccessors;
    }

    /**
     * Returns the group of libraries at jwt
     */
    public JwtLibraryAccessors getJwt() {
        return laccForJwtLibraryAccessors;
    }

    /**
     * Returns the group of libraries at kafka
     */
    public KafkaLibraryAccessors getKafka() {
        return laccForKafkaLibraryAccessors;
    }

    /**
     * Returns the group of libraries at kerby
     */
    public KerbyLibraryAccessors getKerby() {
        return laccForKerbyLibraryAccessors;
    }

    /**
     * Returns the group of libraries at log4j
     */
    public Log4jLibraryAccessors getLog4j() {
        return laccForLog4jLibraryAccessors;
    }

    /**
     * Returns the group of libraries at metrics
     */
    public MetricsLibraryAccessors getMetrics() {
        return laccForMetricsLibraryAccessors;
    }

    /**
     * Returns the group of libraries at micrometer
     */
    public MicrometerLibraryAccessors getMicrometer() {
        return laccForMicrometerLibraryAccessors;
    }

    /**
     * Returns the group of libraries at mockito
     */
    public MockitoLibraryAccessors getMockito() {
        return laccForMockitoLibraryAccessors;
    }

    /**
     * Returns the group of libraries at mockserver
     */
    public MockserverLibraryAccessors getMockserver() {
        return laccForMockserverLibraryAccessors;
    }

    /**
     * Returns the group of libraries at mysql
     */
    public MysqlLibraryAccessors getMysql() {
        return laccForMysqlLibraryAccessors;
    }

    /**
     * Returns the group of libraries at nimbus
     */
    public NimbusLibraryAccessors getNimbus() {
        return laccForNimbusLibraryAccessors;
    }

    /**
     * Returns the group of libraries at okhttp3
     */
    public Okhttp3LibraryAccessors getOkhttp3() {
        return laccForOkhttp3LibraryAccessors;
    }

    /**
     * Returns the group of libraries at openlineage
     */
    public OpenlineageLibraryAccessors getOpenlineage() {
        return laccForOpenlineageLibraryAccessors;
    }

    /**
     * Returns the group of libraries at paimon
     */
    public PaimonLibraryAccessors getPaimon() {
        return laccForPaimonLibraryAccessors;
    }

    /**
     * Returns the group of libraries at postgresql
     */
    public PostgresqlLibraryAccessors getPostgresql() {
        return laccForPostgresqlLibraryAccessors;
    }

    /**
     * Returns the group of libraries at prometheus
     */
    public PrometheusLibraryAccessors getPrometheus() {
        return laccForPrometheusLibraryAccessors;
    }

    /**
     * Returns the group of libraries at ranger
     */
    public RangerLibraryAccessors getRanger() {
        return laccForRangerLibraryAccessors;
    }

    /**
     * Returns the group of libraries at reactor
     */
    public ReactorLibraryAccessors getReactor() {
        return laccForReactorLibraryAccessors;
    }

    /**
     * Returns the group of libraries at slf4j
     */
    public Slf4jLibraryAccessors getSlf4j() {
        return laccForSlf4jLibraryAccessors;
    }

    /**
     * Returns the group of libraries at sqlite
     */
    public SqliteLibraryAccessors getSqlite() {
        return laccForSqliteLibraryAccessors;
    }

    /**
     * Returns the group of libraries at sun
     */
    public SunLibraryAccessors getSun() {
        return laccForSunLibraryAccessors;
    }

    /**
     * Returns the group of libraries at testcontainers
     */
    public TestcontainersLibraryAccessors getTestcontainers() {
        return laccForTestcontainersLibraryAccessors;
    }

    /**
     * Returns the group of libraries at trino
     */
    public TrinoLibraryAccessors getTrino() {
        return laccForTrinoLibraryAccessors;
    }

    /**
     * Returns the group of libraries at woodstox
     */
    public WoodstoxLibraryAccessors getWoodstox() {
        return laccForWoodstoxLibraryAccessors;
    }

    /**
     * Returns the group of versions at versions
     */
    public VersionAccessors getVersions() {
        return vaccForVersionAccessors;
    }

    /**
     * Returns the group of bundles at bundles
     */
    public BundleAccessors getBundles() {
        return baccForBundleAccessors;
    }

    /**
     * Returns the group of plugins at plugins
     */
    public PluginAccessors getPlugins() {
        return paccForPluginAccessors;
    }

    public static class AirliftLibraryAccessors extends SubDependencyFactory {

        public AirliftLibraryAccessors(AbstractExternalDependencyFactory owner) { super(owner); }

            /**
             * Creates a dependency provider for json (io.airlift:json)
             * This dependency was declared in catalog libs.versions.toml
             */
            public Provider<MinimalExternalModuleDependency> getJson() {
                return create("airlift.json");
        }

            /**
             * Creates a dependency provider for resolver (io.airlift.resolver:resolver)
             * This dependency was declared in catalog libs.versions.toml
             */
            public Provider<MinimalExternalModuleDependency> getResolver() {
                return create("airlift.resolver");
        }

    }

    public static class AliyunLibraryAccessors extends SubDependencyFactory {
        private final AliyunCredentialsLibraryAccessors laccForAliyunCredentialsLibraryAccessors = new AliyunCredentialsLibraryAccessors(owner);

        public AliyunLibraryAccessors(AbstractExternalDependencyFactory owner) { super(owner); }

        /**
         * Returns the group of libraries at aliyun.credentials
         */
        public AliyunCredentialsLibraryAccessors getCredentials() {
            return laccForAliyunCredentialsLibraryAccessors;
        }

    }

    public static class AliyunCredentialsLibraryAccessors extends SubDependencyFactory {

        public AliyunCredentialsLibraryAccessors(AbstractExternalDependencyFactory owner) { super(owner); }

            /**
             * Creates a dependency provider for sdk (com.aliyun:credentials-java)
             * This dependency was declared in catalog libs.versions.toml
             */
            public Provider<MinimalExternalModuleDependency> getSdk() {
                return create("aliyun.credentials.sdk");
        }

    }

    public static class AwsLibraryAccessors extends SubDependencyFactory {

        public AwsLibraryAccessors(AbstractExternalDependencyFactory owner) { super(owner); }

            /**
             * Creates a dependency provider for iam (software.amazon.awssdk:iam)
             * This dependency was declared in catalog libs.versions.toml
             */
            public Provider<MinimalExternalModuleDependency> getIam() {
                return create("aws.iam");
        }

            /**
             * Creates a dependency provider for kms (software.amazon.awssdk:kms)
             * This dependency was declared in catalog libs.versions.toml
             */
            public Provider<MinimalExternalModuleDependency> getKms() {
                return create("aws.kms");
        }

            /**
             * Creates a dependency provider for policy (software.amazon.awssdk:iam-policy-builder)
             * This dependency was declared in catalog libs.versions.toml
             */
            public Provider<MinimalExternalModuleDependency> getPolicy() {
                return create("aws.policy");
        }

            /**
             * Creates a dependency provider for s3 (software.amazon.awssdk:s3)
             * This dependency was declared in catalog libs.versions.toml
             */
            public Provider<MinimalExternalModuleDependency> getS3() {
                return create("aws.s3");
        }

            /**
             * Creates a dependency provider for sts (software.amazon.awssdk:sts)
             * This dependency was declared in catalog libs.versions.toml
             */
            public Provider<MinimalExternalModuleDependency> getSts() {
                return create("aws.sts");
        }

    }

    public static class AzureLibraryAccessors extends SubDependencyFactory {
        private final AzureStorageLibraryAccessors laccForAzureStorageLibraryAccessors = new AzureStorageLibraryAccessors(owner);

        public AzureLibraryAccessors(AbstractExternalDependencyFactory owner) { super(owner); }

            /**
             * Creates a dependency provider for identity (com.azure:azure-identity)
             * This dependency was declared in catalog libs.versions.toml
             */
            public Provider<MinimalExternalModuleDependency> getIdentity() {
                return create("azure.identity");
        }

        /**
         * Returns the group of libraries at azure.storage
         */
        public AzureStorageLibraryAccessors getStorage() {
            return laccForAzureStorageLibraryAccessors;
        }

    }

    public static class AzureStorageLibraryAccessors extends SubDependencyFactory {
        private final AzureStorageFileLibraryAccessors laccForAzureStorageFileLibraryAccessors = new AzureStorageFileLibraryAccessors(owner);

        public AzureStorageLibraryAccessors(AbstractExternalDependencyFactory owner) { super(owner); }

        /**
         * Returns the group of libraries at azure.storage.file
         */
        public AzureStorageFileLibraryAccessors getFile() {
            return laccForAzureStorageFileLibraryAccessors;
        }

    }

    public static class AzureStorageFileLibraryAccessors extends SubDependencyFactory {

        public AzureStorageFileLibraryAccessors(AbstractExternalDependencyFactory owner) { super(owner); }

            /**
             * Creates a dependency provider for datalake (com.azure:azure-storage-file-datalake)
             * This dependency was declared in catalog libs.versions.toml
             */
            public Provider<MinimalExternalModuleDependency> getDatalake() {
                return create("azure.storage.file.datalake");
        }

    }

    public static class CommonsLibraryAccessors extends SubDependencyFactory {
        private final CommonsCliLibraryAccessors laccForCommonsCliLibraryAccessors = new CommonsCliLibraryAccessors(owner);

        public CommonsLibraryAccessors(AbstractExternalDependencyFactory owner) { super(owner); }

            /**
             * Creates a dependency provider for collections3 (commons-collections:commons-collections)
             * This dependency was declared in catalog libs.versions.toml
             */
            public Provider<MinimalExternalModuleDependency> getCollections3() {
                return create("commons.collections3");
        }

            /**
             * Creates a dependency provider for collections4 (org.apache.commons:commons-collections4)
             * This dependency was declared in catalog libs.versions.toml
             */
            public Provider<MinimalExternalModuleDependency> getCollections4() {
                return create("commons.collections4");
        }

            /**
             * Creates a dependency provider for configuration1 (commons-configuration:commons-configuration)
             * This dependency was declared in catalog libs.versions.toml
             */
            public Provider<MinimalExternalModuleDependency> getConfiguration1() {
                return create("commons.configuration1");
        }

            /**
             * Creates a dependency provider for csv (org.apache.commons:commons-csv)
             * This dependency was declared in catalog libs.versions.toml
             */
            public Provider<MinimalExternalModuleDependency> getCsv() {
                return create("commons.csv");
        }

            /**
             * Creates a dependency provider for dbcp2 (org.apache.commons:commons-dbcp2)
             * This dependency was declared in catalog libs.versions.toml
             */
            public Provider<MinimalExternalModuleDependency> getDbcp2() {
                return create("commons.dbcp2");
        }

            /**
             * Creates a dependency provider for io (commons-io:commons-io)
             * This dependency was declared in catalog libs.versions.toml
             */
            public Provider<MinimalExternalModuleDependency> getIo() {
                return create("commons.io");
        }

            /**
             * Creates a dependency provider for lang (commons-lang:commons-lang)
             * This dependency was declared in catalog libs.versions.toml
             */
            public Provider<MinimalExternalModuleDependency> getLang() {
                return create("commons.lang");
        }

            /**
             * Creates a dependency provider for lang3 (org.apache.commons:commons-lang3)
             * This dependency was declared in catalog libs.versions.toml
             */
            public Provider<MinimalExternalModuleDependency> getLang3() {
                return create("commons.lang3");
        }

            /**
             * Creates a dependency provider for logging (commons-logging:commons-logging)
             * This dependency was declared in catalog libs.versions.toml
             */
            public Provider<MinimalExternalModuleDependency> getLogging() {
                return create("commons.logging");
        }

        /**
         * Returns the group of libraries at commons.cli
         */
        public CommonsCliLibraryAccessors getCli() {
            return laccForCommonsCliLibraryAccessors;
        }

    }

    public static class CommonsCliLibraryAccessors extends SubDependencyFactory implements DependencyNotationSupplier {

        public CommonsCliLibraryAccessors(AbstractExternalDependencyFactory owner) { super(owner); }

            /**
             * Creates a dependency provider for cli (commons-cli:commons-cli)
             * This dependency was declared in catalog libs.versions.toml
             */
            public Provider<MinimalExternalModuleDependency> asProvider() {
                return create("commons.cli");
        }

            /**
             * Creates a dependency provider for new (commons-cli:commons-cli)
             * This dependency was declared in catalog libs.versions.toml
             */
            public Provider<MinimalExternalModuleDependency> getNew() {
                return create("commons.cli.new");
        }

    }

    public static class ConcurrentLibraryAccessors extends SubDependencyFactory {

        public ConcurrentLibraryAccessors(AbstractExternalDependencyFactory owner) { super(owner); }

            /**
             * Creates a dependency provider for trees (com.googlecode.concurrent-trees:concurrent-trees)
             * This dependency was declared in catalog libs.versions.toml
             */
            public Provider<MinimalExternalModuleDependency> getTrees() {
                return create("concurrent.trees");
        }

    }

    public static class CuratorLibraryAccessors extends SubDependencyFactory {

        public CuratorLibraryAccessors(AbstractExternalDependencyFactory owner) { super(owner); }

            /**
             * Creates a dependency provider for test (org.apache.curator:curator-test)
             * This dependency was declared in catalog libs.versions.toml
             */
            public Provider<MinimalExternalModuleDependency> getTest() {
                return create("curator.test");
        }

    }

    public static class DatanucleusLibraryAccessors extends SubDependencyFactory {
        private final DatanucleusApiLibraryAccessors laccForDatanucleusApiLibraryAccessors = new DatanucleusApiLibraryAccessors(owner);

        public DatanucleusLibraryAccessors(AbstractExternalDependencyFactory owner) { super(owner); }

            /**
             * Creates a dependency provider for core (org.datanucleus:datanucleus-core)
             * This dependency was declared in catalog libs.versions.toml
             */
            public Provider<MinimalExternalModuleDependency> getCore() {
                return create("datanucleus.core");
        }

            /**
             * Creates a dependency provider for jdo (org.datanucleus:javax.jdo)
             * This dependency was declared in catalog libs.versions.toml
             */
            public Provider<MinimalExternalModuleDependency> getJdo() {
                return create("datanucleus.jdo");
        }

            /**
             * Creates a dependency provider for rdbms (org.datanucleus:datanucleus-rdbms)
             * This dependency was declared in catalog libs.versions.toml
             */
            public Provider<MinimalExternalModuleDependency> getRdbms() {
                return create("datanucleus.rdbms");
        }

        /**
         * Returns the group of libraries at datanucleus.api
         */
        public DatanucleusApiLibraryAccessors getApi() {
            return laccForDatanucleusApiLibraryAccessors;
        }

    }

    public static class DatanucleusApiLibraryAccessors extends SubDependencyFactory {

        public DatanucleusApiLibraryAccessors(AbstractExternalDependencyFactory owner) { super(owner); }

            /**
             * Creates a dependency provider for jdo (org.datanucleus:datanucleus-api-jdo)
             * This dependency was declared in catalog libs.versions.toml
             */
            public Provider<MinimalExternalModuleDependency> getJdo() {
                return create("datanucleus.api.jdo");
        }

    }

    public static class GoogleLibraryAccessors extends SubDependencyFactory {
        private final GoogleAuthLibraryAccessors laccForGoogleAuthLibraryAccessors = new GoogleAuthLibraryAccessors(owner);

        public GoogleLibraryAccessors(AbstractExternalDependencyFactory owner) { super(owner); }

        /**
         * Returns the group of libraries at google.auth
         */
        public GoogleAuthLibraryAccessors getAuth() {
            return laccForGoogleAuthLibraryAccessors;
        }

    }

    public static class GoogleAuthLibraryAccessors extends SubDependencyFactory {

        public GoogleAuthLibraryAccessors(AbstractExternalDependencyFactory owner) { super(owner); }

            /**
             * Creates a dependency provider for credentials (com.google.auth:google-auth-library-credentials)
             * This dependency was declared in catalog libs.versions.toml
             */
            public Provider<MinimalExternalModuleDependency> getCredentials() {
                return create("google.auth.credentials");
        }

            /**
             * Creates a dependency provider for http (com.google.auth:google-auth-library-oauth2-http)
             * This dependency was declared in catalog libs.versions.toml
             */
            public Provider<MinimalExternalModuleDependency> getHttp() {
                return create("google.auth.http");
        }

    }

    public static class Hadoop2LibraryAccessors extends SubDependencyFactory {
        private final Hadoop2HdfsLibraryAccessors laccForHadoop2HdfsLibraryAccessors = new Hadoop2HdfsLibraryAccessors(owner);
        private final Hadoop2MapreduceLibraryAccessors laccForHadoop2MapreduceLibraryAccessors = new Hadoop2MapreduceLibraryAccessors(owner);

        public Hadoop2LibraryAccessors(AbstractExternalDependencyFactory owner) { super(owner); }

            /**
             * Creates a dependency provider for auth (org.apache.hadoop:hadoop-auth)
             * This dependency was declared in catalog libs.versions.toml
             */
            public Provider<MinimalExternalModuleDependency> getAuth() {
                return create("hadoop2.auth");
        }

            /**
             * Creates a dependency provider for aws (org.apache.hadoop:hadoop-aws)
             * This dependency was declared in catalog libs.versions.toml
             */
            public Provider<MinimalExternalModuleDependency> getAws() {
                return create("hadoop2.aws");
        }

            /**
             * Creates a dependency provider for common (org.apache.hadoop:hadoop-common)
             * This dependency was declared in catalog libs.versions.toml
             */
            public Provider<MinimalExternalModuleDependency> getCommon() {
                return create("hadoop2.common");
        }

        /**
         * Returns the group of libraries at hadoop2.hdfs
         */
        public Hadoop2HdfsLibraryAccessors getHdfs() {
            return laccForHadoop2HdfsLibraryAccessors;
        }

        /**
         * Returns the group of libraries at hadoop2.mapreduce
         */
        public Hadoop2MapreduceLibraryAccessors getMapreduce() {
            return laccForHadoop2MapreduceLibraryAccessors;
        }

    }

    public static class Hadoop2HdfsLibraryAccessors extends SubDependencyFactory implements DependencyNotationSupplier {

        public Hadoop2HdfsLibraryAccessors(AbstractExternalDependencyFactory owner) { super(owner); }

            /**
             * Creates a dependency provider for hdfs (org.apache.hadoop:hadoop-hdfs)
             * This dependency was declared in catalog libs.versions.toml
             */
            public Provider<MinimalExternalModuleDependency> asProvider() {
                return create("hadoop2.hdfs");
        }

            /**
             * Creates a dependency provider for client (org.apache.hadoop:hadoop-hdfs-client)
             * This dependency was declared in catalog libs.versions.toml
             */
            public Provider<MinimalExternalModuleDependency> getClient() {
                return create("hadoop2.hdfs.client");
        }

    }

    public static class Hadoop2MapreduceLibraryAccessors extends SubDependencyFactory {
        private final Hadoop2MapreduceClientLibraryAccessors laccForHadoop2MapreduceClientLibraryAccessors = new Hadoop2MapreduceClientLibraryAccessors(owner);

        public Hadoop2MapreduceLibraryAccessors(AbstractExternalDependencyFactory owner) { super(owner); }

        /**
         * Returns the group of libraries at hadoop2.mapreduce.client
         */
        public Hadoop2MapreduceClientLibraryAccessors getClient() {
            return laccForHadoop2MapreduceClientLibraryAccessors;
        }

    }

    public static class Hadoop2MapreduceClientLibraryAccessors extends SubDependencyFactory {

        public Hadoop2MapreduceClientLibraryAccessors(AbstractExternalDependencyFactory owner) { super(owner); }

            /**
             * Creates a dependency provider for core (org.apache.hadoop:hadoop-mapreduce-client-core)
             * This dependency was declared in catalog libs.versions.toml
             */
            public Provider<MinimalExternalModuleDependency> getCore() {
                return create("hadoop2.mapreduce.client.core");
        }

    }

    public static class Hadoop3LibraryAccessors extends SubDependencyFactory {
        private final Hadoop3ClientLibraryAccessors laccForHadoop3ClientLibraryAccessors = new Hadoop3ClientLibraryAccessors(owner);

        public Hadoop3LibraryAccessors(AbstractExternalDependencyFactory owner) { super(owner); }

            /**
             * Creates a dependency provider for abs (org.apache.hadoop:hadoop-azure)
             * This dependency was declared in catalog libs.versions.toml
             */
            public Provider<MinimalExternalModuleDependency> getAbs() {
                return create("hadoop3.abs");
        }

            /**
             * Creates a dependency provider for aws (org.apache.hadoop:hadoop-aws)
             * This dependency was declared in catalog libs.versions.toml
             */
            public Provider<MinimalExternalModuleDependency> getAws() {
                return create("hadoop3.aws");
        }

            /**
             * Creates a dependency provider for common (org.apache.hadoop:hadoop-common)
             * This dependency was declared in catalog libs.versions.toml
             */
            public Provider<MinimalExternalModuleDependency> getCommon() {
                return create("hadoop3.common");
        }

            /**
             * Creates a dependency provider for gcs (com.google.cloud.bigdataoss:gcs-connector)
             * This dependency was declared in catalog libs.versions.toml
             */
            public Provider<MinimalExternalModuleDependency> getGcs() {
                return create("hadoop3.gcs");
        }

            /**
             * Creates a dependency provider for hdfs (org.apache.hadoop:hadoop-hdfs)
             * This dependency was declared in catalog libs.versions.toml
             */
            public Provider<MinimalExternalModuleDependency> getHdfs() {
                return create("hadoop3.hdfs");
        }

            /**
             * Creates a dependency provider for minicluster (org.apache.hadoop:hadoop-minicluster)
             * This dependency was declared in catalog libs.versions.toml
             */
            public Provider<MinimalExternalModuleDependency> getMinicluster() {
                return create("hadoop3.minicluster");
        }

            /**
             * Creates a dependency provider for oss (org.apache.hadoop:hadoop-aliyun)
             * This dependency was declared in catalog libs.versions.toml
             */
            public Provider<MinimalExternalModuleDependency> getOss() {
                return create("hadoop3.oss");
        }

        /**
         * Returns the group of libraries at hadoop3.client
         */
        public Hadoop3ClientLibraryAccessors getClient() {
            return laccForHadoop3ClientLibraryAccessors;
        }

    }

    public static class Hadoop3ClientLibraryAccessors extends SubDependencyFactory implements DependencyNotationSupplier {

        public Hadoop3ClientLibraryAccessors(AbstractExternalDependencyFactory owner) { super(owner); }

            /**
             * Creates a dependency provider for client (org.apache.hadoop:hadoop-client)
             * This dependency was declared in catalog libs.versions.toml
             */
            public Provider<MinimalExternalModuleDependency> asProvider() {
                return create("hadoop3.client");
        }

            /**
             * Creates a dependency provider for api (org.apache.hadoop:hadoop-client-api)
             * This dependency was declared in catalog libs.versions.toml
             */
            public Provider<MinimalExternalModuleDependency> getApi() {
                return create("hadoop3.client.api");
        }

            /**
             * Creates a dependency provider for runtime (org.apache.hadoop:hadoop-client-runtime)
             * This dependency was declared in catalog libs.versions.toml
             */
            public Provider<MinimalExternalModuleDependency> getRuntime() {
                return create("hadoop3.client.runtime");
        }

    }

    public static class Hive2LibraryAccessors extends SubDependencyFactory {

        public Hive2LibraryAccessors(AbstractExternalDependencyFactory owner) { super(owner); }

            /**
             * Creates a dependency provider for common (org.apache.hive:hive-common)
             * This dependency was declared in catalog libs.versions.toml
             */
            public Provider<MinimalExternalModuleDependency> getCommon() {
                return create("hive2.common");
        }

            /**
             * Creates a dependency provider for exec (org.apache.hive:hive-exec)
             * This dependency was declared in catalog libs.versions.toml
             */
            public Provider<MinimalExternalModuleDependency> getExec() {
                return create("hive2.exec");
        }

            /**
             * Creates a dependency provider for jdbc (org.apache.hive:hive-jdbc)
             * This dependency was declared in catalog libs.versions.toml
             */
            public Provider<MinimalExternalModuleDependency> getJdbc() {
                return create("hive2.jdbc");
        }

            /**
             * Creates a dependency provider for metastore (org.apache.hive:hive-metastore)
             * This dependency was declared in catalog libs.versions.toml
             */
            public Provider<MinimalExternalModuleDependency> getMetastore() {
                return create("hive2.metastore");
        }

    }

    public static class HtraceLibraryAccessors extends SubDependencyFactory {

        public HtraceLibraryAccessors(AbstractExternalDependencyFactory owner) { super(owner); }

            /**
             * Creates a dependency provider for core4 (org.apache.htrace:htrace-core4)
             * This dependency was declared in catalog libs.versions.toml
             */
            public Provider<MinimalExternalModuleDependency> getCore4() {
                return create("htrace.core4");
        }

    }

    public static class IcebergLibraryAccessors extends SubDependencyFactory {
        private final IcebergAwsLibraryAccessors laccForIcebergAwsLibraryAccessors = new IcebergAwsLibraryAccessors(owner);
        private final IcebergAzureLibraryAccessors laccForIcebergAzureLibraryAccessors = new IcebergAzureLibraryAccessors(owner);
        private final IcebergGcpLibraryAccessors laccForIcebergGcpLibraryAccessors = new IcebergGcpLibraryAccessors(owner);
        private final IcebergHiveLibraryAccessors laccForIcebergHiveLibraryAccessors = new IcebergHiveLibraryAccessors(owner);

        public IcebergLibraryAccessors(AbstractExternalDependencyFactory owner) { super(owner); }

            /**
             * Creates a dependency provider for aliyun (org.apache.iceberg:iceberg-aliyun)
             * This dependency was declared in catalog libs.versions.toml
             */
            public Provider<MinimalExternalModuleDependency> getAliyun() {
                return create("iceberg.aliyun");
        }

            /**
             * Creates a dependency provider for api (org.apache.iceberg:iceberg-api)
             * This dependency was declared in catalog libs.versions.toml
             */
            public Provider<MinimalExternalModuleDependency> getApi() {
                return create("iceberg.api");
        }

            /**
             * Creates a dependency provider for core (org.apache.iceberg:iceberg-core)
             * This dependency was declared in catalog libs.versions.toml
             */
            public Provider<MinimalExternalModuleDependency> getCore() {
                return create("iceberg.core");
        }

        /**
         * Returns the group of libraries at iceberg.aws
         */
        public IcebergAwsLibraryAccessors getAws() {
            return laccForIcebergAwsLibraryAccessors;
        }

        /**
         * Returns the group of libraries at iceberg.azure
         */
        public IcebergAzureLibraryAccessors getAzure() {
            return laccForIcebergAzureLibraryAccessors;
        }

        /**
         * Returns the group of libraries at iceberg.gcp
         */
        public IcebergGcpLibraryAccessors getGcp() {
            return laccForIcebergGcpLibraryAccessors;
        }

        /**
         * Returns the group of libraries at iceberg.hive
         */
        public IcebergHiveLibraryAccessors getHive() {
            return laccForIcebergHiveLibraryAccessors;
        }

    }

    public static class IcebergAwsLibraryAccessors extends SubDependencyFactory implements DependencyNotationSupplier {

        public IcebergAwsLibraryAccessors(AbstractExternalDependencyFactory owner) { super(owner); }

            /**
             * Creates a dependency provider for aws (org.apache.iceberg:iceberg-aws)
             * This dependency was declared in catalog libs.versions.toml
             */
            public Provider<MinimalExternalModuleDependency> asProvider() {
                return create("iceberg.aws");
        }

            /**
             * Creates a dependency provider for bundle (org.apache.iceberg:iceberg-aws-bundle)
             * This dependency was declared in catalog libs.versions.toml
             */
            public Provider<MinimalExternalModuleDependency> getBundle() {
                return create("iceberg.aws.bundle");
        }

    }

    public static class IcebergAzureLibraryAccessors extends SubDependencyFactory implements DependencyNotationSupplier {

        public IcebergAzureLibraryAccessors(AbstractExternalDependencyFactory owner) { super(owner); }

            /**
             * Creates a dependency provider for azure (org.apache.iceberg:iceberg-azure)
             * This dependency was declared in catalog libs.versions.toml
             */
            public Provider<MinimalExternalModuleDependency> asProvider() {
                return create("iceberg.azure");
        }

            /**
             * Creates a dependency provider for bundle (org.apache.iceberg:iceberg-azure-bundle)
             * This dependency was declared in catalog libs.versions.toml
             */
            public Provider<MinimalExternalModuleDependency> getBundle() {
                return create("iceberg.azure.bundle");
        }

    }

    public static class IcebergGcpLibraryAccessors extends SubDependencyFactory implements DependencyNotationSupplier {

        public IcebergGcpLibraryAccessors(AbstractExternalDependencyFactory owner) { super(owner); }

            /**
             * Creates a dependency provider for gcp (org.apache.iceberg:iceberg-gcp)
             * This dependency was declared in catalog libs.versions.toml
             */
            public Provider<MinimalExternalModuleDependency> asProvider() {
                return create("iceberg.gcp");
        }

            /**
             * Creates a dependency provider for bundle (org.apache.iceberg:iceberg-gcp-bundle)
             * This dependency was declared in catalog libs.versions.toml
             */
            public Provider<MinimalExternalModuleDependency> getBundle() {
                return create("iceberg.gcp.bundle");
        }

    }

    public static class IcebergHiveLibraryAccessors extends SubDependencyFactory {

        public IcebergHiveLibraryAccessors(AbstractExternalDependencyFactory owner) { super(owner); }

            /**
             * Creates a dependency provider for metastore (org.apache.iceberg:iceberg-hive-metastore)
             * This dependency was declared in catalog libs.versions.toml
             */
            public Provider<MinimalExternalModuleDependency> getMetastore() {
                return create("iceberg.hive.metastore");
        }

    }

    public static class ImmutablesLibraryAccessors extends SubDependencyFactory {

        public ImmutablesLibraryAccessors(AbstractExternalDependencyFactory owner) { super(owner); }

            /**
             * Creates a dependency provider for value (org.immutables:value)
             * This dependency was declared in catalog libs.versions.toml
             */
            public Provider<MinimalExternalModuleDependency> getValue() {
                return create("immutables.value");
        }

    }

    public static class JacksonLibraryAccessors extends SubDependencyFactory {
        private final JacksonDataformatLibraryAccessors laccForJacksonDataformatLibraryAccessors = new JacksonDataformatLibraryAccessors(owner);
        private final JacksonDatatypeLibraryAccessors laccForJacksonDatatypeLibraryAccessors = new JacksonDatatypeLibraryAccessors(owner);

        public JacksonLibraryAccessors(AbstractExternalDependencyFactory owner) { super(owner); }

            /**
             * Creates a dependency provider for annotations (com.fasterxml.jackson.core:jackson-annotations)
             * This dependency was declared in catalog libs.versions.toml
             */
            public Provider<MinimalExternalModuleDependency> getAnnotations() {
                return create("jackson.annotations");
        }

            /**
             * Creates a dependency provider for databind (com.fasterxml.jackson.core:jackson-databind)
             * This dependency was declared in catalog libs.versions.toml
             */
            public Provider<MinimalExternalModuleDependency> getDatabind() {
                return create("jackson.databind");
        }

        /**
         * Returns the group of libraries at jackson.dataformat
         */
        public JacksonDataformatLibraryAccessors getDataformat() {
            return laccForJacksonDataformatLibraryAccessors;
        }

        /**
         * Returns the group of libraries at jackson.datatype
         */
        public JacksonDatatypeLibraryAccessors getDatatype() {
            return laccForJacksonDatatypeLibraryAccessors;
        }

    }

    public static class JacksonDataformatLibraryAccessors extends SubDependencyFactory {

        public JacksonDataformatLibraryAccessors(AbstractExternalDependencyFactory owner) { super(owner); }

            /**
             * Creates a dependency provider for yaml (com.fasterxml.jackson.dataformat:jackson-dataformat-yaml)
             * This dependency was declared in catalog libs.versions.toml
             */
            public Provider<MinimalExternalModuleDependency> getYaml() {
                return create("jackson.dataformat.yaml");
        }

    }

    public static class JacksonDatatypeLibraryAccessors extends SubDependencyFactory {

        public JacksonDatatypeLibraryAccessors(AbstractExternalDependencyFactory owner) { super(owner); }

            /**
             * Creates a dependency provider for jdk8 (com.fasterxml.jackson.datatype:jackson-datatype-jdk8)
             * This dependency was declared in catalog libs.versions.toml
             */
            public Provider<MinimalExternalModuleDependency> getJdk8() {
                return create("jackson.datatype.jdk8");
        }

            /**
             * Creates a dependency provider for jsr310 (com.fasterxml.jackson.datatype:jackson-datatype-jsr310)
             * This dependency was declared in catalog libs.versions.toml
             */
            public Provider<MinimalExternalModuleDependency> getJsr310() {
                return create("jackson.datatype.jsr310");
        }

    }

    public static class JakartaLibraryAccessors extends SubDependencyFactory {
        private final JakartaValidationLibraryAccessors laccForJakartaValidationLibraryAccessors = new JakartaValidationLibraryAccessors(owner);

        public JakartaLibraryAccessors(AbstractExternalDependencyFactory owner) { super(owner); }

        /**
         * Returns the group of libraries at jakarta.validation
         */
        public JakartaValidationLibraryAccessors getValidation() {
            return laccForJakartaValidationLibraryAccessors;
        }

    }

    public static class JakartaValidationLibraryAccessors extends SubDependencyFactory {

        public JakartaValidationLibraryAccessors(AbstractExternalDependencyFactory owner) { super(owner); }

            /**
             * Creates a dependency provider for api (jakarta.validation:jakarta.validation-api)
             * This dependency was declared in catalog libs.versions.toml
             */
            public Provider<MinimalExternalModuleDependency> getApi() {
                return create("jakarta.validation.api");
        }

    }

    public static class JavaxLibraryAccessors extends SubDependencyFactory {
        private final JavaxJaxbLibraryAccessors laccForJavaxJaxbLibraryAccessors = new JavaxJaxbLibraryAccessors(owner);
        private final JavaxWsLibraryAccessors laccForJavaxWsLibraryAccessors = new JavaxWsLibraryAccessors(owner);

        public JavaxLibraryAccessors(AbstractExternalDependencyFactory owner) { super(owner); }

        /**
         * Returns the group of libraries at javax.jaxb
         */
        public JavaxJaxbLibraryAccessors getJaxb() {
            return laccForJavaxJaxbLibraryAccessors;
        }

        /**
         * Returns the group of libraries at javax.ws
         */
        public JavaxWsLibraryAccessors getWs() {
            return laccForJavaxWsLibraryAccessors;
        }

    }

    public static class JavaxJaxbLibraryAccessors extends SubDependencyFactory {

        public JavaxJaxbLibraryAccessors(AbstractExternalDependencyFactory owner) { super(owner); }

            /**
             * Creates a dependency provider for api (javax.xml.bind:jaxb-api)
             * This dependency was declared in catalog libs.versions.toml
             */
            public Provider<MinimalExternalModuleDependency> getApi() {
                return create("javax.jaxb.api");
        }

    }

    public static class JavaxWsLibraryAccessors extends SubDependencyFactory {
        private final JavaxWsRsLibraryAccessors laccForJavaxWsRsLibraryAccessors = new JavaxWsRsLibraryAccessors(owner);

        public JavaxWsLibraryAccessors(AbstractExternalDependencyFactory owner) { super(owner); }

        /**
         * Returns the group of libraries at javax.ws.rs
         */
        public JavaxWsRsLibraryAccessors getRs() {
            return laccForJavaxWsRsLibraryAccessors;
        }

    }

    public static class JavaxWsRsLibraryAccessors extends SubDependencyFactory {

        public JavaxWsRsLibraryAccessors(AbstractExternalDependencyFactory owner) { super(owner); }

            /**
             * Creates a dependency provider for api (javax.ws.rs:javax.ws.rs-api)
             * This dependency was declared in catalog libs.versions.toml
             */
            public Provider<MinimalExternalModuleDependency> getApi() {
                return create("javax.ws.rs.api");
        }

    }

    public static class JerseyLibraryAccessors extends SubDependencyFactory {
        private final JerseyContainerLibraryAccessors laccForJerseyContainerLibraryAccessors = new JerseyContainerLibraryAccessors(owner);
        private final JerseyMediaLibraryAccessors laccForJerseyMediaLibraryAccessors = new JerseyMediaLibraryAccessors(owner);
        private final JerseyTestLibraryAccessors laccForJerseyTestLibraryAccessors = new JerseyTestLibraryAccessors(owner);

        public JerseyLibraryAccessors(AbstractExternalDependencyFactory owner) { super(owner); }

            /**
             * Creates a dependency provider for hk2 (org.glassfish.jersey.inject:jersey-hk2)
             * This dependency was declared in catalog libs.versions.toml
             */
            public Provider<MinimalExternalModuleDependency> getHk2() {
                return create("jersey.hk2");
        }

            /**
             * Creates a dependency provider for server (org.glassfish.jersey.core:jersey-server)
             * This dependency was declared in catalog libs.versions.toml
             */
            public Provider<MinimalExternalModuleDependency> getServer() {
                return create("jersey.server");
        }

        /**
         * Returns the group of libraries at jersey.container
         */
        public JerseyContainerLibraryAccessors getContainer() {
            return laccForJerseyContainerLibraryAccessors;
        }

        /**
         * Returns the group of libraries at jersey.media
         */
        public JerseyMediaLibraryAccessors getMedia() {
            return laccForJerseyMediaLibraryAccessors;
        }

        /**
         * Returns the group of libraries at jersey.test
         */
        public JerseyTestLibraryAccessors getTest() {
            return laccForJerseyTestLibraryAccessors;
        }

    }

    public static class JerseyContainerLibraryAccessors extends SubDependencyFactory {
        private final JerseyContainerJettyLibraryAccessors laccForJerseyContainerJettyLibraryAccessors = new JerseyContainerJettyLibraryAccessors(owner);
        private final JerseyContainerServletLibraryAccessors laccForJerseyContainerServletLibraryAccessors = new JerseyContainerServletLibraryAccessors(owner);

        public JerseyContainerLibraryAccessors(AbstractExternalDependencyFactory owner) { super(owner); }

        /**
         * Returns the group of libraries at jersey.container.jetty
         */
        public JerseyContainerJettyLibraryAccessors getJetty() {
            return laccForJerseyContainerJettyLibraryAccessors;
        }

        /**
         * Returns the group of libraries at jersey.container.servlet
         */
        public JerseyContainerServletLibraryAccessors getServlet() {
            return laccForJerseyContainerServletLibraryAccessors;
        }

    }

    public static class JerseyContainerJettyLibraryAccessors extends SubDependencyFactory {

        public JerseyContainerJettyLibraryAccessors(AbstractExternalDependencyFactory owner) { super(owner); }

            /**
             * Creates a dependency provider for http (org.glassfish.jersey.containers:jersey-container-jetty-http)
             * This dependency was declared in catalog libs.versions.toml
             */
            public Provider<MinimalExternalModuleDependency> getHttp() {
                return create("jersey.container.jetty.http");
        }

    }

    public static class JerseyContainerServletLibraryAccessors extends SubDependencyFactory {

        public JerseyContainerServletLibraryAccessors(AbstractExternalDependencyFactory owner) { super(owner); }

            /**
             * Creates a dependency provider for core (org.glassfish.jersey.containers:jersey-container-servlet-core)
             * This dependency was declared in catalog libs.versions.toml
             */
            public Provider<MinimalExternalModuleDependency> getCore() {
                return create("jersey.container.servlet.core");
        }

    }

    public static class JerseyMediaLibraryAccessors extends SubDependencyFactory {
        private final JerseyMediaJsonLibraryAccessors laccForJerseyMediaJsonLibraryAccessors = new JerseyMediaJsonLibraryAccessors(owner);

        public JerseyMediaLibraryAccessors(AbstractExternalDependencyFactory owner) { super(owner); }

        /**
         * Returns the group of libraries at jersey.media.json
         */
        public JerseyMediaJsonLibraryAccessors getJson() {
            return laccForJerseyMediaJsonLibraryAccessors;
        }

    }

    public static class JerseyMediaJsonLibraryAccessors extends SubDependencyFactory {

        public JerseyMediaJsonLibraryAccessors(AbstractExternalDependencyFactory owner) { super(owner); }

            /**
             * Creates a dependency provider for jackson (org.glassfish.jersey.media:jersey-media-json-jackson)
             * This dependency was declared in catalog libs.versions.toml
             */
            public Provider<MinimalExternalModuleDependency> getJackson() {
                return create("jersey.media.json.jackson");
        }

    }

    public static class JerseyTestLibraryAccessors extends SubDependencyFactory {
        private final JerseyTestFrameworkLibraryAccessors laccForJerseyTestFrameworkLibraryAccessors = new JerseyTestFrameworkLibraryAccessors(owner);

        public JerseyTestLibraryAccessors(AbstractExternalDependencyFactory owner) { super(owner); }

        /**
         * Returns the group of libraries at jersey.test.framework
         */
        public JerseyTestFrameworkLibraryAccessors getFramework() {
            return laccForJerseyTestFrameworkLibraryAccessors;
        }

    }

    public static class JerseyTestFrameworkLibraryAccessors extends SubDependencyFactory {
        private final JerseyTestFrameworkProviderLibraryAccessors laccForJerseyTestFrameworkProviderLibraryAccessors = new JerseyTestFrameworkProviderLibraryAccessors(owner);

        public JerseyTestFrameworkLibraryAccessors(AbstractExternalDependencyFactory owner) { super(owner); }

            /**
             * Creates a dependency provider for core (org.glassfish.jersey.test-framework:jersey-test-framework-core)
             * This dependency was declared in catalog libs.versions.toml
             */
            public Provider<MinimalExternalModuleDependency> getCore() {
                return create("jersey.test.framework.core");
        }

        /**
         * Returns the group of libraries at jersey.test.framework.provider
         */
        public JerseyTestFrameworkProviderLibraryAccessors getProvider() {
            return laccForJerseyTestFrameworkProviderLibraryAccessors;
        }

    }

    public static class JerseyTestFrameworkProviderLibraryAccessors extends SubDependencyFactory {

        public JerseyTestFrameworkProviderLibraryAccessors(AbstractExternalDependencyFactory owner) { super(owner); }

            /**
             * Creates a dependency provider for jetty (org.glassfish.jersey.test-framework.providers:jersey-test-framework-provider-jetty)
             * This dependency was declared in catalog libs.versions.toml
             */
            public Provider<MinimalExternalModuleDependency> getJetty() {
                return create("jersey.test.framework.provider.jetty");
        }

    }

    public static class JettyLibraryAccessors extends SubDependencyFactory {

        public JettyLibraryAccessors(AbstractExternalDependencyFactory owner) { super(owner); }

            /**
             * Creates a dependency provider for server (org.eclipse.jetty:jetty-server)
             * This dependency was declared in catalog libs.versions.toml
             */
            public Provider<MinimalExternalModuleDependency> getServer() {
                return create("jetty.server");
        }

            /**
             * Creates a dependency provider for servlet (org.eclipse.jetty:jetty-servlet)
             * This dependency was declared in catalog libs.versions.toml
             */
            public Provider<MinimalExternalModuleDependency> getServlet() {
                return create("jetty.servlet");
        }

            /**
             * Creates a dependency provider for servlets (org.eclipse.jetty:jetty-servlets)
             * This dependency was declared in catalog libs.versions.toml
             */
            public Provider<MinimalExternalModuleDependency> getServlets() {
                return create("jetty.servlets");
        }

            /**
             * Creates a dependency provider for webapp (org.eclipse.jetty:jetty-webapp)
             * This dependency was declared in catalog libs.versions.toml
             */
            public Provider<MinimalExternalModuleDependency> getWebapp() {
                return create("jetty.webapp");
        }

    }

    public static class JlineLibraryAccessors extends SubDependencyFactory {

        public JlineLibraryAccessors(AbstractExternalDependencyFactory owner) { super(owner); }

            /**
             * Creates a dependency provider for terminal (org.jline:jline-terminal)
             * This dependency was declared in catalog libs.versions.toml
             */
            public Provider<MinimalExternalModuleDependency> getTerminal() {
                return create("jline.terminal");
        }

    }

    public static class JoddLibraryAccessors extends SubDependencyFactory {

        public JoddLibraryAccessors(AbstractExternalDependencyFactory owner) { super(owner); }

            /**
             * Creates a dependency provider for core (org.jodd:jodd-core)
             * This dependency was declared in catalog libs.versions.toml
             */
            public Provider<MinimalExternalModuleDependency> getCore() {
                return create("jodd.core");
        }

    }

    public static class JunitLibraryAccessors extends SubDependencyFactory {
        private final JunitJupiterLibraryAccessors laccForJunitJupiterLibraryAccessors = new JunitJupiterLibraryAccessors(owner);

        public JunitLibraryAccessors(AbstractExternalDependencyFactory owner) { super(owner); }

        /**
         * Returns the group of libraries at junit.jupiter
         */
        public JunitJupiterLibraryAccessors getJupiter() {
            return laccForJunitJupiterLibraryAccessors;
        }

    }

    public static class JunitJupiterLibraryAccessors extends SubDependencyFactory {

        public JunitJupiterLibraryAccessors(AbstractExternalDependencyFactory owner) { super(owner); }

            /**
             * Creates a dependency provider for api (org.junit.jupiter:junit-jupiter-api)
             * This dependency was declared in catalog libs.versions.toml
             */
            public Provider<MinimalExternalModuleDependency> getApi() {
                return create("junit.jupiter.api");
        }

            /**
             * Creates a dependency provider for engine (org.junit.jupiter:junit-jupiter-engine)
             * This dependency was declared in catalog libs.versions.toml
             */
            public Provider<MinimalExternalModuleDependency> getEngine() {
                return create("junit.jupiter.engine");
        }

            /**
             * Creates a dependency provider for params (org.junit.jupiter:junit-jupiter-params)
             * This dependency was declared in catalog libs.versions.toml
             */
            public Provider<MinimalExternalModuleDependency> getParams() {
                return create("junit.jupiter.params");
        }

    }

    public static class JwtLibraryAccessors extends SubDependencyFactory {

        public JwtLibraryAccessors(AbstractExternalDependencyFactory owner) { super(owner); }

            /**
             * Creates a dependency provider for api (io.jsonwebtoken:jjwt-api)
             * This dependency was declared in catalog libs.versions.toml
             */
            public Provider<MinimalExternalModuleDependency> getApi() {
                return create("jwt.api");
        }

            /**
             * Creates a dependency provider for gson (io.jsonwebtoken:jjwt-gson)
             * This dependency was declared in catalog libs.versions.toml
             */
            public Provider<MinimalExternalModuleDependency> getGson() {
                return create("jwt.gson");
        }

            /**
             * Creates a dependency provider for impl (io.jsonwebtoken:jjwt-impl)
             * This dependency was declared in catalog libs.versions.toml
             */
            public Provider<MinimalExternalModuleDependency> getImpl() {
                return create("jwt.impl");
        }

    }

    public static class KafkaLibraryAccessors extends SubDependencyFactory implements DependencyNotationSupplier {

        public KafkaLibraryAccessors(AbstractExternalDependencyFactory owner) { super(owner); }

            /**
             * Creates a dependency provider for kafka (org.apache.kafka:kafka_2.12)
             * This dependency was declared in catalog libs.versions.toml
             */
            public Provider<MinimalExternalModuleDependency> asProvider() {
                return create("kafka");
        }

            /**
             * Creates a dependency provider for clients (org.apache.kafka:kafka-clients)
             * This dependency was declared in catalog libs.versions.toml
             */
            public Provider<MinimalExternalModuleDependency> getClients() {
                return create("kafka.clients");
        }

    }

    public static class KerbyLibraryAccessors extends SubDependencyFactory {

        public KerbyLibraryAccessors(AbstractExternalDependencyFactory owner) { super(owner); }

            /**
             * Creates a dependency provider for core (org.apache.kerby:kerb-core)
             * This dependency was declared in catalog libs.versions.toml
             */
            public Provider<MinimalExternalModuleDependency> getCore() {
                return create("kerby.core");
        }

            /**
             * Creates a dependency provider for simplekdc (org.apache.kerby:kerb-simplekdc)
             * This dependency was declared in catalog libs.versions.toml
             */
            public Provider<MinimalExternalModuleDependency> getSimplekdc() {
                return create("kerby.simplekdc");
        }

    }

    public static class Log4jLibraryAccessors extends SubDependencyFactory {
        private final Log4j12LibraryAccessors laccForLog4j12LibraryAccessors = new Log4j12LibraryAccessors(owner);
        private final Log4jLayoutLibraryAccessors laccForLog4jLayoutLibraryAccessors = new Log4jLayoutLibraryAccessors(owner);
        private final Log4jSlf4j2LibraryAccessors laccForLog4jSlf4j2LibraryAccessors = new Log4jSlf4j2LibraryAccessors(owner);

        public Log4jLibraryAccessors(AbstractExternalDependencyFactory owner) { super(owner); }

            /**
             * Creates a dependency provider for api (org.apache.logging.log4j:log4j-api)
             * This dependency was declared in catalog libs.versions.toml
             */
            public Provider<MinimalExternalModuleDependency> getApi() {
                return create("log4j.api");
        }

            /**
             * Creates a dependency provider for core (org.apache.logging.log4j:log4j-core)
             * This dependency was declared in catalog libs.versions.toml
             */
            public Provider<MinimalExternalModuleDependency> getCore() {
                return create("log4j.core");
        }

        /**
         * Returns the group of libraries at log4j.12
         */
        public Log4j12LibraryAccessors get12() {
            return laccForLog4j12LibraryAccessors;
        }

        /**
         * Returns the group of libraries at log4j.layout
         */
        public Log4jLayoutLibraryAccessors getLayout() {
            return laccForLog4jLayoutLibraryAccessors;
        }

        /**
         * Returns the group of libraries at log4j.slf4j2
         */
        public Log4jSlf4j2LibraryAccessors getSlf4j2() {
            return laccForLog4jSlf4j2LibraryAccessors;
        }

    }

    public static class Log4j12LibraryAccessors extends SubDependencyFactory {

        public Log4j12LibraryAccessors(AbstractExternalDependencyFactory owner) { super(owner); }

            /**
             * Creates a dependency provider for api (org.apache.logging.log4j:log4j-1.2-api)
             * This dependency was declared in catalog libs.versions.toml
             */
            public Provider<MinimalExternalModuleDependency> getApi() {
                return create("log4j.12.api");
        }

    }

    public static class Log4jLayoutLibraryAccessors extends SubDependencyFactory {
        private final Log4jLayoutTemplateLibraryAccessors laccForLog4jLayoutTemplateLibraryAccessors = new Log4jLayoutTemplateLibraryAccessors(owner);

        public Log4jLayoutLibraryAccessors(AbstractExternalDependencyFactory owner) { super(owner); }

        /**
         * Returns the group of libraries at log4j.layout.template
         */
        public Log4jLayoutTemplateLibraryAccessors getTemplate() {
            return laccForLog4jLayoutTemplateLibraryAccessors;
        }

    }

    public static class Log4jLayoutTemplateLibraryAccessors extends SubDependencyFactory {

        public Log4jLayoutTemplateLibraryAccessors(AbstractExternalDependencyFactory owner) { super(owner); }

            /**
             * Creates a dependency provider for json (org.apache.logging.log4j:log4j-layout-template-json)
             * This dependency was declared in catalog libs.versions.toml
             */
            public Provider<MinimalExternalModuleDependency> getJson() {
                return create("log4j.layout.template.json");
        }

    }

    public static class Log4jSlf4j2LibraryAccessors extends SubDependencyFactory {

        public Log4jSlf4j2LibraryAccessors(AbstractExternalDependencyFactory owner) { super(owner); }

            /**
             * Creates a dependency provider for impl (org.apache.logging.log4j:log4j-slf4j2-impl)
             * This dependency was declared in catalog libs.versions.toml
             */
            public Provider<MinimalExternalModuleDependency> getImpl() {
                return create("log4j.slf4j2.impl");
        }

    }

    public static class MetricsLibraryAccessors extends SubDependencyFactory {

        public MetricsLibraryAccessors(AbstractExternalDependencyFactory owner) { super(owner); }

            /**
             * Creates a dependency provider for core (io.dropwizard.metrics:metrics-core)
             * This dependency was declared in catalog libs.versions.toml
             */
            public Provider<MinimalExternalModuleDependency> getCore() {
                return create("metrics.core");
        }

            /**
             * Creates a dependency provider for jersey2 (io.dropwizard.metrics:metrics-jersey2)
             * This dependency was declared in catalog libs.versions.toml
             */
            public Provider<MinimalExternalModuleDependency> getJersey2() {
                return create("metrics.jersey2");
        }

            /**
             * Creates a dependency provider for jmx (io.dropwizard.metrics:metrics-jmx)
             * This dependency was declared in catalog libs.versions.toml
             */
            public Provider<MinimalExternalModuleDependency> getJmx() {
                return create("metrics.jmx");
        }

            /**
             * Creates a dependency provider for jvm (io.dropwizard.metrics:metrics-jvm)
             * This dependency was declared in catalog libs.versions.toml
             */
            public Provider<MinimalExternalModuleDependency> getJvm() {
                return create("metrics.jvm");
        }

            /**
             * Creates a dependency provider for servlets (io.dropwizard.metrics:metrics-servlets)
             * This dependency was declared in catalog libs.versions.toml
             */
            public Provider<MinimalExternalModuleDependency> getServlets() {
                return create("metrics.servlets");
        }

    }

    public static class MicrometerLibraryAccessors extends SubDependencyFactory {

        public MicrometerLibraryAccessors(AbstractExternalDependencyFactory owner) { super(owner); }

            /**
             * Creates a dependency provider for core (io.micrometer:micrometer-core)
             * This dependency was declared in catalog libs.versions.toml
             */
            public Provider<MinimalExternalModuleDependency> getCore() {
                return create("micrometer.core");
        }

    }

    public static class MockitoLibraryAccessors extends SubDependencyFactory {

        public MockitoLibraryAccessors(AbstractExternalDependencyFactory owner) { super(owner); }

            /**
             * Creates a dependency provider for core (org.mockito:mockito-core)
             * This dependency was declared in catalog libs.versions.toml
             */
            public Provider<MinimalExternalModuleDependency> getCore() {
                return create("mockito.core");
        }

            /**
             * Creates a dependency provider for inline (org.mockito:mockito-inline)
             * This dependency was declared in catalog libs.versions.toml
             */
            public Provider<MinimalExternalModuleDependency> getInline() {
                return create("mockito.inline");
        }

    }

    public static class MockserverLibraryAccessors extends SubDependencyFactory {
        private final MockserverClientLibraryAccessors laccForMockserverClientLibraryAccessors = new MockserverClientLibraryAccessors(owner);

        public MockserverLibraryAccessors(AbstractExternalDependencyFactory owner) { super(owner); }

            /**
             * Creates a dependency provider for netty (org.mock-server:mockserver-netty)
             * This dependency was declared in catalog libs.versions.toml
             */
            public Provider<MinimalExternalModuleDependency> getNetty() {
                return create("mockserver.netty");
        }

        /**
         * Returns the group of libraries at mockserver.client
         */
        public MockserverClientLibraryAccessors getClient() {
            return laccForMockserverClientLibraryAccessors;
        }

    }

    public static class MockserverClientLibraryAccessors extends SubDependencyFactory {

        public MockserverClientLibraryAccessors(AbstractExternalDependencyFactory owner) { super(owner); }

            /**
             * Creates a dependency provider for java (org.mock-server:mockserver-client-java)
             * This dependency was declared in catalog libs.versions.toml
             */
            public Provider<MinimalExternalModuleDependency> getJava() {
                return create("mockserver.client.java");
        }

    }

    public static class MysqlLibraryAccessors extends SubDependencyFactory {

        public MysqlLibraryAccessors(AbstractExternalDependencyFactory owner) { super(owner); }

            /**
             * Creates a dependency provider for driver (mysql:mysql-connector-java)
             * This dependency was declared in catalog libs.versions.toml
             */
            public Provider<MinimalExternalModuleDependency> getDriver() {
                return create("mysql.driver");
        }

    }

    public static class NimbusLibraryAccessors extends SubDependencyFactory {
        private final NimbusJoseLibraryAccessors laccForNimbusJoseLibraryAccessors = new NimbusJoseLibraryAccessors(owner);

        public NimbusLibraryAccessors(AbstractExternalDependencyFactory owner) { super(owner); }

        /**
         * Returns the group of libraries at nimbus.jose
         */
        public NimbusJoseLibraryAccessors getJose() {
            return laccForNimbusJoseLibraryAccessors;
        }

    }

    public static class NimbusJoseLibraryAccessors extends SubDependencyFactory {

        public NimbusJoseLibraryAccessors(AbstractExternalDependencyFactory owner) { super(owner); }

            /**
             * Creates a dependency provider for jwt (com.nimbusds:nimbus-jose-jwt)
             * This dependency was declared in catalog libs.versions.toml
             */
            public Provider<MinimalExternalModuleDependency> getJwt() {
                return create("nimbus.jose.jwt");
        }

    }

    public static class Okhttp3LibraryAccessors extends SubDependencyFactory {

        public Okhttp3LibraryAccessors(AbstractExternalDependencyFactory owner) { super(owner); }

            /**
             * Creates a dependency provider for loginterceptor (com.squareup.okhttp3:logging-interceptor)
             * This dependency was declared in catalog libs.versions.toml
             */
            public Provider<MinimalExternalModuleDependency> getLoginterceptor() {
                return create("okhttp3.loginterceptor");
        }

    }

    public static class OpenlineageLibraryAccessors extends SubDependencyFactory {

        public OpenlineageLibraryAccessors(AbstractExternalDependencyFactory owner) { super(owner); }

            /**
             * Creates a dependency provider for java (io.openlineage:openlineage-java)
             * This dependency was declared in catalog libs.versions.toml
             */
            public Provider<MinimalExternalModuleDependency> getJava() {
                return create("openlineage.java");
        }

    }

    public static class PaimonLibraryAccessors extends SubDependencyFactory {
        private final PaimonHiveLibraryAccessors laccForPaimonHiveLibraryAccessors = new PaimonHiveLibraryAccessors(owner);

        public PaimonLibraryAccessors(AbstractExternalDependencyFactory owner) { super(owner); }

            /**
             * Creates a dependency provider for core (org.apache.paimon:paimon-core)
             * This dependency was declared in catalog libs.versions.toml
             */
            public Provider<MinimalExternalModuleDependency> getCore() {
                return create("paimon.core");
        }

            /**
             * Creates a dependency provider for format (org.apache.paimon:paimon-format)
             * This dependency was declared in catalog libs.versions.toml
             */
            public Provider<MinimalExternalModuleDependency> getFormat() {
                return create("paimon.format");
        }

            /**
             * Creates a dependency provider for oss (org.apache.paimon:paimon-oss)
             * This dependency was declared in catalog libs.versions.toml
             */
            public Provider<MinimalExternalModuleDependency> getOss() {
                return create("paimon.oss");
        }

            /**
             * Creates a dependency provider for s3 (org.apache.paimon:paimon-s3)
             * This dependency was declared in catalog libs.versions.toml
             */
            public Provider<MinimalExternalModuleDependency> getS3() {
                return create("paimon.s3");
        }

            /**
             * Creates a dependency provider for spark (org.apache.paimon:paimon-spark)
             * This dependency was declared in catalog libs.versions.toml
             */
            public Provider<MinimalExternalModuleDependency> getSpark() {
                return create("paimon.spark");
        }

        /**
         * Returns the group of libraries at paimon.hive
         */
        public PaimonHiveLibraryAccessors getHive() {
            return laccForPaimonHiveLibraryAccessors;
        }

    }

    public static class PaimonHiveLibraryAccessors extends SubDependencyFactory {

        public PaimonHiveLibraryAccessors(AbstractExternalDependencyFactory owner) { super(owner); }

            /**
             * Creates a dependency provider for catalog (org.apache.paimon:paimon-hive-catalog)
             * This dependency was declared in catalog libs.versions.toml
             */
            public Provider<MinimalExternalModuleDependency> getCatalog() {
                return create("paimon.hive.catalog");
        }

    }

    public static class PostgresqlLibraryAccessors extends SubDependencyFactory {

        public PostgresqlLibraryAccessors(AbstractExternalDependencyFactory owner) { super(owner); }

            /**
             * Creates a dependency provider for driver (org.postgresql:postgresql)
             * This dependency was declared in catalog libs.versions.toml
             */
            public Provider<MinimalExternalModuleDependency> getDriver() {
                return create("postgresql.driver");
        }

    }

    public static class PrometheusLibraryAccessors extends SubDependencyFactory {

        public PrometheusLibraryAccessors(AbstractExternalDependencyFactory owner) { super(owner); }

            /**
             * Creates a dependency provider for client (io.prometheus:simpleclient)
             * This dependency was declared in catalog libs.versions.toml
             */
            public Provider<MinimalExternalModuleDependency> getClient() {
                return create("prometheus.client");
        }

            /**
             * Creates a dependency provider for dropwizard (io.prometheus:simpleclient_dropwizard)
             * This dependency was declared in catalog libs.versions.toml
             */
            public Provider<MinimalExternalModuleDependency> getDropwizard() {
                return create("prometheus.dropwizard");
        }

            /**
             * Creates a dependency provider for servlet (io.prometheus:simpleclient_servlet)
             * This dependency was declared in catalog libs.versions.toml
             */
            public Provider<MinimalExternalModuleDependency> getServlet() {
                return create("prometheus.servlet");
        }

    }

    public static class RangerLibraryAccessors extends SubDependencyFactory {

        public RangerLibraryAccessors(AbstractExternalDependencyFactory owner) { super(owner); }

            /**
             * Creates a dependency provider for intg (org.apache.ranger:ranger-intg)
             * This dependency was declared in catalog libs.versions.toml
             */
            public Provider<MinimalExternalModuleDependency> getIntg() {
                return create("ranger.intg");
        }

    }

    public static class ReactorLibraryAccessors extends SubDependencyFactory {
        private final ReactorNettyLibraryAccessors laccForReactorNettyLibraryAccessors = new ReactorNettyLibraryAccessors(owner);

        public ReactorLibraryAccessors(AbstractExternalDependencyFactory owner) { super(owner); }

        /**
         * Returns the group of libraries at reactor.netty
         */
        public ReactorNettyLibraryAccessors getNetty() {
            return laccForReactorNettyLibraryAccessors;
        }

    }

    public static class ReactorNettyLibraryAccessors extends SubDependencyFactory {

        public ReactorNettyLibraryAccessors(AbstractExternalDependencyFactory owner) { super(owner); }

            /**
             * Creates a dependency provider for core (io.projectreactor.netty:reactor-netty-core)
             * This dependency was declared in catalog libs.versions.toml
             */
            public Provider<MinimalExternalModuleDependency> getCore() {
                return create("reactor.netty.core");
        }

            /**
             * Creates a dependency provider for http (io.projectreactor.netty:reactor-netty-http)
             * This dependency was declared in catalog libs.versions.toml
             */
            public Provider<MinimalExternalModuleDependency> getHttp() {
                return create("reactor.netty.http");
        }

    }

    public static class Slf4jLibraryAccessors extends SubDependencyFactory {

        public Slf4jLibraryAccessors(AbstractExternalDependencyFactory owner) { super(owner); }

            /**
             * Creates a dependency provider for api (org.slf4j:slf4j-api)
             * This dependency was declared in catalog libs.versions.toml
             */
            public Provider<MinimalExternalModuleDependency> getApi() {
                return create("slf4j.api");
        }

            /**
             * Creates a dependency provider for jdk14 (org.slf4j:slf4j-jdk14)
             * This dependency was declared in catalog libs.versions.toml
             */
            public Provider<MinimalExternalModuleDependency> getJdk14() {
                return create("slf4j.jdk14");
        }

            /**
             * Creates a dependency provider for simple (org.slf4j:slf4j-simple)
             * This dependency was declared in catalog libs.versions.toml
             */
            public Provider<MinimalExternalModuleDependency> getSimple() {
                return create("slf4j.simple");
        }

    }

    public static class SqliteLibraryAccessors extends SubDependencyFactory {

        public SqliteLibraryAccessors(AbstractExternalDependencyFactory owner) { super(owner); }

            /**
             * Creates a dependency provider for jdbc (org.xerial:sqlite-jdbc)
             * This dependency was declared in catalog libs.versions.toml
             */
            public Provider<MinimalExternalModuleDependency> getJdbc() {
                return create("sqlite.jdbc");
        }

    }

    public static class SunLibraryAccessors extends SubDependencyFactory {

        public SunLibraryAccessors(AbstractExternalDependencyFactory owner) { super(owner); }

            /**
             * Creates a dependency provider for activation (com.sun.activation:javax.activation)
             * This dependency was declared in catalog libs.versions.toml
             */
            public Provider<MinimalExternalModuleDependency> getActivation() {
                return create("sun.activation");
        }

    }

    public static class TestcontainersLibraryAccessors extends SubDependencyFactory implements DependencyNotationSupplier {
        private final TestcontainersJunitLibraryAccessors laccForTestcontainersJunitLibraryAccessors = new TestcontainersJunitLibraryAccessors(owner);

        public TestcontainersLibraryAccessors(AbstractExternalDependencyFactory owner) { super(owner); }

            /**
             * Creates a dependency provider for testcontainers (org.testcontainers:testcontainers)
             * This dependency was declared in catalog libs.versions.toml
             */
            public Provider<MinimalExternalModuleDependency> asProvider() {
                return create("testcontainers");
        }

            /**
             * Creates a dependency provider for localstack (org.testcontainers:localstack)
             * This dependency was declared in catalog libs.versions.toml
             */
            public Provider<MinimalExternalModuleDependency> getLocalstack() {
                return create("testcontainers.localstack");
        }

            /**
             * Creates a dependency provider for mysql (org.testcontainers:mysql)
             * This dependency was declared in catalog libs.versions.toml
             */
            public Provider<MinimalExternalModuleDependency> getMysql() {
                return create("testcontainers.mysql");
        }

            /**
             * Creates a dependency provider for postgresql (org.testcontainers:postgresql)
             * This dependency was declared in catalog libs.versions.toml
             */
            public Provider<MinimalExternalModuleDependency> getPostgresql() {
                return create("testcontainers.postgresql");
        }

        /**
         * Returns the group of libraries at testcontainers.junit
         */
        public TestcontainersJunitLibraryAccessors getJunit() {
            return laccForTestcontainersJunitLibraryAccessors;
        }

    }

    public static class TestcontainersJunitLibraryAccessors extends SubDependencyFactory {

        public TestcontainersJunitLibraryAccessors(AbstractExternalDependencyFactory owner) { super(owner); }

            /**
             * Creates a dependency provider for jupiter (org.testcontainers:junit-jupiter)
             * This dependency was declared in catalog libs.versions.toml
             */
            public Provider<MinimalExternalModuleDependency> getJupiter() {
                return create("testcontainers.junit.jupiter");
        }

    }

    public static class TrinoLibraryAccessors extends SubDependencyFactory {

        public TrinoLibraryAccessors(AbstractExternalDependencyFactory owner) { super(owner); }

            /**
             * Creates a dependency provider for cli (io.trino:trino-cli)
             * This dependency was declared in catalog libs.versions.toml
             */
            public Provider<MinimalExternalModuleDependency> getCli() {
                return create("trino.cli");
        }

            /**
             * Creates a dependency provider for client (io.trino:trino-client)
             * This dependency was declared in catalog libs.versions.toml
             */
            public Provider<MinimalExternalModuleDependency> getClient() {
                return create("trino.client");
        }

            /**
             * Creates a dependency provider for jdbc (io.trino:trino-jdbc)
             * This dependency was declared in catalog libs.versions.toml
             */
            public Provider<MinimalExternalModuleDependency> getJdbc() {
                return create("trino.jdbc");
        }

            /**
             * Creates a dependency provider for memory (io.trino:trino-memory)
             * This dependency was declared in catalog libs.versions.toml
             */
            public Provider<MinimalExternalModuleDependency> getMemory() {
                return create("trino.memory");
        }

            /**
             * Creates a dependency provider for spi (io.trino:trino-spi)
             * This dependency was declared in catalog libs.versions.toml
             */
            public Provider<MinimalExternalModuleDependency> getSpi() {
                return create("trino.spi");
        }

            /**
             * Creates a dependency provider for testing (io.trino:trino-testing)
             * This dependency was declared in catalog libs.versions.toml
             */
            public Provider<MinimalExternalModuleDependency> getTesting() {
                return create("trino.testing");
        }

    }

    public static class WoodstoxLibraryAccessors extends SubDependencyFactory {

        public WoodstoxLibraryAccessors(AbstractExternalDependencyFactory owner) { super(owner); }

            /**
             * Creates a dependency provider for core (com.fasterxml.woodstox:woodstox-core)
             * This dependency was declared in catalog libs.versions.toml
             */
            public Provider<MinimalExternalModuleDependency> getCore() {
                return create("woodstox.core");
        }

    }

    public static class VersionAccessors extends VersionFactory  {

        private final AirliftVersionAccessors vaccForAirliftVersionAccessors = new AirliftVersionAccessors(providers, config);
        private final AliyunVersionAccessors vaccForAliyunVersionAccessors = new AliyunVersionAccessors(providers, config);
        private final AzureVersionAccessors vaccForAzureVersionAccessors = new AzureVersionAccessors(providers, config);
        private final CommonsVersionAccessors vaccForCommonsVersionAccessors = new CommonsVersionAccessors(providers, config);
        private final ConcurrentVersionAccessors vaccForConcurrentVersionAccessors = new ConcurrentVersionAccessors(providers, config);
        private final DatanucleusVersionAccessors vaccForDatanucleusVersionAccessors = new DatanucleusVersionAccessors(providers, config);
        private final ErrorVersionAccessors vaccForErrorVersionAccessors = new ErrorVersionAccessors(providers, config);
        private final GoogleVersionAccessors vaccForGoogleVersionAccessors = new GoogleVersionAccessors(providers, config);
        private final GradleVersionAccessors vaccForGradleVersionAccessors = new GradleVersionAccessors(providers, config);
        private final HadoopVersionAccessors vaccForHadoopVersionAccessors = new HadoopVersionAccessors(providers, config);
        private final Hadoop3VersionAccessors vaccForHadoop3VersionAccessors = new Hadoop3VersionAccessors(providers, config);
        private final HtraceVersionAccessors vaccForHtraceVersionAccessors = new HtraceVersionAccessors(providers, config);
        private final ImmutablesVersionAccessors vaccForImmutablesVersionAccessors = new ImmutablesVersionAccessors(providers, config);
        private final JakartaVersionAccessors vaccForJakartaVersionAccessors = new JakartaVersionAccessors(providers, config);
        private final JavaxVersionAccessors vaccForJavaxVersionAccessors = new JavaxVersionAccessors(providers, config);
        private final JmhVersionAccessors vaccForJmhVersionAccessors = new JmhVersionAccessors(providers, config);
        private final MicrometerVersionAccessors vaccForMicrometerVersionAccessors = new MicrometerVersionAccessors(providers, config);
        private final NimbusVersionAccessors vaccForNimbusVersionAccessors = new NimbusVersionAccessors(providers, config);
        private final NodeVersionAccessors vaccForNodeVersionAccessors = new NodeVersionAccessors(providers, config);
        private final PublishVersionAccessors vaccForPublishVersionAccessors = new PublishVersionAccessors(providers, config);
        private final RatVersionAccessors vaccForRatVersionAccessors = new RatVersionAccessors(providers, config);
        private final ReactorVersionAccessors vaccForReactorVersionAccessors = new ReactorVersionAccessors(providers, config);
        private final ScalaVersionAccessors vaccForScalaVersionAccessors = new ScalaVersionAccessors(providers, config);
        private final ShadowVersionAccessors vaccForShadowVersionAccessors = new ShadowVersionAccessors(providers, config);
        private final SpotlessVersionAccessors vaccForSpotlessVersionAccessors = new SpotlessVersionAccessors(providers, config);
        private final SqliteVersionAccessors vaccForSqliteVersionAccessors = new SqliteVersionAccessors(providers, config);
        private final SunVersionAccessors vaccForSunVersionAccessors = new SunVersionAccessors(providers, config);
        private final WoodstoxVersionAccessors vaccForWoodstoxVersionAccessors = new WoodstoxVersionAccessors(providers, config);
        public VersionAccessors(ProviderFactory providers, DefaultVersionCatalog config) { super(providers, config); }

            /**
             * Returns the version associated to this alias: awaitility (4.2.1)
             * If the version is a rich version and that its not expressible as a
             * single version string, then an empty string is returned.
             * This version was declared in catalog libs.versions.toml
             */
            public Provider<String> getAwaitility() { return getVersion("awaitility"); }

            /**
             * Returns the version associated to this alias: awssdk (2.29.52)
             * If the version is a rich version and that its not expressible as a
             * single version string, then an empty string is returned.
             * This version was declared in catalog libs.versions.toml
             */
            public Provider<String> getAwssdk() { return getVersion("awssdk"); }

            /**
             * Returns the version associated to this alias: caffeine (2.9.3)
             * If the version is a rich version and that its not expressible as a
             * single version string, then an empty string is returned.
             * This version was declared in catalog libs.versions.toml
             */
            public Provider<String> getCaffeine() { return getVersion("caffeine"); }

            /**
             * Returns the version associated to this alias: cglib (2.2)
             * If the version is a rich version and that its not expressible as a
             * single version string, then an empty string is returned.
             * This version was declared in catalog libs.versions.toml
             */
            public Provider<String> getCglib() { return getVersion("cglib"); }

            /**
             * Returns the version associated to this alias: curator (2.12.0)
             * If the version is a rich version and that its not expressible as a
             * single version string, then an empty string is returned.
             * This version was declared in catalog libs.versions.toml
             */
            public Provider<String> getCurator() { return getVersion("curator"); }

            /**
             * Returns the version associated to this alias: derby (10.14.2.0)
             * If the version is a rich version and that its not expressible as a
             * single version string, then an empty string is returned.
             * This version was declared in catalog libs.versions.toml
             */
            public Provider<String> getDerby() { return getVersion("derby"); }

            /**
             * Returns the version associated to this alias: flink (1.18.0)
             * If the version is a rich version and that its not expressible as a
             * single version string, then an empty string is returned.
             * This version was declared in catalog libs.versions.toml
             */
            public Provider<String> getFlink() { return getVersion("flink"); }

            /**
             * Returns the version associated to this alias: flinkjdbc (3.2.0-1.18)
             * If the version is a rich version and that its not expressible as a
             * single version string, then an empty string is returned.
             * This version was declared in catalog libs.versions.toml
             */
            public Provider<String> getFlinkjdbc() { return getVersion("flinkjdbc"); }

            /**
             * Returns the version associated to this alias: guava (32.1.3-jre)
             * If the version is a rich version and that its not expressible as a
             * single version string, then an empty string is returned.
             * This version was declared in catalog libs.versions.toml
             */
            public Provider<String> getGuava() { return getVersion("guava"); }

            /**
             * Returns the version associated to this alias: h2db (1.4.200)
             * If the version is a rich version and that its not expressible as a
             * single version string, then an empty string is returned.
             * This version was declared in catalog libs.versions.toml
             */
            public Provider<String> getH2db() { return getVersion("h2db"); }

            /**
             * Returns the version associated to this alias: hadoop2 (2.10.2)
             * If the version is a rich version and that its not expressible as a
             * single version string, then an empty string is returned.
             * This version was declared in catalog libs.versions.toml
             */
            public Provider<String> getHadoop2() { return getVersion("hadoop2"); }

            /**
             * Returns the version associated to this alias: hive2 (2.3.9)
             * If the version is a rich version and that its not expressible as a
             * single version string, then an empty string is returned.
             * This version was declared in catalog libs.versions.toml
             */
            public Provider<String> getHive2() { return getVersion("hive2"); }

            /**
             * Returns the version associated to this alias: httpclient (4.4.1)
             * If the version is a rich version and that its not expressible as a
             * single version string, then an empty string is returned.
             * This version was declared in catalog libs.versions.toml
             */
            public Provider<String> getHttpclient() { return getVersion("httpclient"); }

            /**
             * Returns the version associated to this alias: httpclient5 (5.4.4)
             * If the version is a rich version and that its not expressible as a
             * single version string, then an empty string is returned.
             * This version was declared in catalog libs.versions.toml
             */
            public Provider<String> getHttpclient5() { return getVersion("httpclient5"); }

            /**
             * Returns the version associated to this alias: httpcore5 (5.3.4)
             * If the version is a rich version and that its not expressible as a
             * single version string, then an empty string is returned.
             * This version was declared in catalog libs.versions.toml
             */
            public Provider<String> getHttpcore5() { return getVersion("httpcore5"); }

            /**
             * Returns the version associated to this alias: hudi (0.15.0)
             * If the version is a rich version and that its not expressible as a
             * single version string, then an empty string is returned.
             * This version was declared in catalog libs.versions.toml
             */
            public Provider<String> getHudi() { return getVersion("hudi"); }

            /**
             * Returns the version associated to this alias: iceberg (1.9.2)
             * If the version is a rich version and that its not expressible as a
             * single version string, then an empty string is returned.
             * This version was declared in catalog libs.versions.toml
             */
            public Provider<String> getIceberg() { return getVersion("iceberg"); }

            /**
             * Returns the version associated to this alias: iceberg4connector (1.6.1)
             * If the version is a rich version and that its not expressible as a
             * single version string, then an empty string is returned.
             * This version was declared in catalog libs.versions.toml
             */
            public Provider<String> getIceberg4connector() { return getVersion("iceberg4connector"); }

            /**
             * Returns the version associated to this alias: jackson (2.15.2)
             * If the version is a rich version and that its not expressible as a
             * single version string, then an empty string is returned.
             * This version was declared in catalog libs.versions.toml
             */
            public Provider<String> getJackson() { return getVersion("jackson"); }

            /**
             * Returns the version associated to this alias: jcasbin (1.81.0)
             * If the version is a rich version and that its not expressible as a
             * single version string, then an empty string is returned.
             * This version was declared in catalog libs.versions.toml
             */
            public Provider<String> getJcasbin() { return getVersion("jcasbin"); }

            /**
             * Returns the version associated to this alias: jcstress (0.8.15)
             * If the version is a rich version and that its not expressible as a
             * single version string, then an empty string is returned.
             * This version was declared in catalog libs.versions.toml
             */
            public Provider<String> getJcstress() { return getVersion("jcstress"); }

            /**
             * Returns the version associated to this alias: jersey (2.41)
             * If the version is a rich version and that its not expressible as a
             * single version string, then an empty string is returned.
             * This version was declared in catalog libs.versions.toml
             */
            public Provider<String> getJersey() { return getVersion("jersey"); }

            /**
             * Returns the version associated to this alias: jettison (1.1)
             * If the version is a rich version and that its not expressible as a
             * single version string, then an empty string is returned.
             * This version was declared in catalog libs.versions.toml
             */
            public Provider<String> getJettison() { return getVersion("jettison"); }

            /**
             * Returns the version associated to this alias: jetty (9.4.51.v20230217)
             * If the version is a rich version and that its not expressible as a
             * single version string, then an empty string is returned.
             * This version was declared in catalog libs.versions.toml
             */
            public Provider<String> getJetty() { return getVersion("jetty"); }

            /**
             * Returns the version associated to this alias: jline (3.21.0)
             * If the version is a rich version and that its not expressible as a
             * single version string, then an empty string is returned.
             * This version was declared in catalog libs.versions.toml
             */
            public Provider<String> getJline() { return getVersion("jline"); }

            /**
             * Returns the version associated to this alias: jodd (3.5.2)
             * If the version is a rich version and that its not expressible as a
             * single version string, then an empty string is returned.
             * This version was declared in catalog libs.versions.toml
             */
            public Provider<String> getJodd() { return getVersion("jodd"); }

            /**
             * Returns the version associated to this alias: junit (5.8.1)
             * If the version is a rich version and that its not expressible as a
             * single version string, then an empty string is returned.
             * This version was declared in catalog libs.versions.toml
             */
            public Provider<String> getJunit() { return getVersion("junit"); }

            /**
             * Returns the version associated to this alias: jwt (0.11.1)
             * If the version is a rich version and that its not expressible as a
             * single version string, then an empty string is returned.
             * This version was declared in catalog libs.versions.toml
             */
            public Provider<String> getJwt() { return getVersion("jwt"); }

            /**
             * Returns the version associated to this alias: kafka (3.4.0)
             * If the version is a rich version and that its not expressible as a
             * single version string, then an empty string is returned.
             * This version was declared in catalog libs.versions.toml
             */
            public Provider<String> getKafka() { return getVersion("kafka"); }

            /**
             * Returns the version associated to this alias: kerby (2.0.3)
             * If the version is a rich version and that its not expressible as a
             * single version string, then an empty string is returned.
             * This version was declared in catalog libs.versions.toml
             */
            public Provider<String> getKerby() { return getVersion("kerby"); }

            /**
             * Returns the version associated to this alias: kyuubi4authz (1.10.2)
             * If the version is a rich version and that its not expressible as a
             * single version string, then an empty string is returned.
             * This version was declared in catalog libs.versions.toml
             */
            public Provider<String> getKyuubi4authz() { return getVersion("kyuubi4authz"); }

            /**
             * Returns the version associated to this alias: kyuubi4spark (1.10.2)
             * If the version is a rich version and that its not expressible as a
             * single version string, then an empty string is returned.
             * This version was declared in catalog libs.versions.toml
             */
            public Provider<String> getKyuubi4spark() { return getVersion("kyuubi4spark"); }

            /**
             * Returns the version associated to this alias: lance (0.34.0)
             * If the version is a rich version and that its not expressible as a
             * single version string, then an empty string is returned.
             * This version was declared in catalog libs.versions.toml
             */
            public Provider<String> getLance() { return getVersion("lance"); }

            /**
             * Returns the version associated to this alias: log4j (2.24.3)
             * If the version is a rich version and that its not expressible as a
             * single version string, then an empty string is returned.
             * This version was declared in catalog libs.versions.toml
             */
            public Provider<String> getLog4j() { return getVersion("log4j"); }

            /**
             * Returns the version associated to this alias: lombok (1.18.20)
             * If the version is a rich version and that its not expressible as a
             * single version string, then an empty string is returned.
             * This version was declared in catalog libs.versions.toml
             */
            public Provider<String> getLombok() { return getVersion("lombok"); }

            /**
             * Returns the version associated to this alias: mail (1.4.1)
             * If the version is a rich version and that its not expressible as a
             * single version string, then an empty string is returned.
             * This version was declared in catalog libs.versions.toml
             */
            public Provider<String> getMail() { return getVersion("mail"); }

            /**
             * Returns the version associated to this alias: metrics (4.2.25)
             * If the version is a rich version and that its not expressible as a
             * single version string, then an empty string is returned.
             * This version was declared in catalog libs.versions.toml
             */
            public Provider<String> getMetrics() { return getVersion("metrics"); }

            /**
             * Returns the version associated to this alias: mockito (4.11.0)
             * If the version is a rich version and that its not expressible as a
             * single version string, then an empty string is returned.
             * This version was declared in catalog libs.versions.toml
             */
            public Provider<String> getMockito() { return getVersion("mockito"); }

            /**
             * Returns the version associated to this alias: mockserver (5.15.0)
             * If the version is a rich version and that its not expressible as a
             * single version string, then an empty string is returned.
             * This version was declared in catalog libs.versions.toml
             */
            public Provider<String> getMockserver() { return getVersion("mockserver"); }

            /**
             * Returns the version associated to this alias: mybatis (3.5.6)
             * If the version is a rich version and that its not expressible as a
             * single version string, then an empty string is returned.
             * This version was declared in catalog libs.versions.toml
             */
            public Provider<String> getMybatis() { return getVersion("mybatis"); }

            /**
             * Returns the version associated to this alias: mysql (8.0.33)
             * If the version is a rich version and that its not expressible as a
             * single version string, then an empty string is returned.
             * This version was declared in catalog libs.versions.toml
             */
            public Provider<String> getMysql() { return getVersion("mysql"); }

            /**
             * Returns the version associated to this alias: ognl (3.4.7)
             * If the version is a rich version and that its not expressible as a
             * single version string, then an empty string is returned.
             * This version was declared in catalog libs.versions.toml
             */
            public Provider<String> getOgnl() { return getVersion("ognl"); }

            /**
             * Returns the version associated to this alias: okhttp3 (4.11.0)
             * If the version is a rich version and that its not expressible as a
             * single version string, then an empty string is returned.
             * This version was declared in catalog libs.versions.toml
             */
            public Provider<String> getOkhttp3() { return getVersion("okhttp3"); }

            /**
             * Returns the version associated to this alias: opencsv (2.3)
             * If the version is a rich version and that its not expressible as a
             * single version string, then an empty string is returned.
             * This version was declared in catalog libs.versions.toml
             */
            public Provider<String> getOpencsv() { return getVersion("opencsv"); }

            /**
             * Returns the version associated to this alias: openlineage (1.29.0)
             * If the version is a rich version and that its not expressible as a
             * single version string, then an empty string is returned.
             * This version was declared in catalog libs.versions.toml
             */
            public Provider<String> getOpenlineage() { return getVersion("openlineage"); }

            /**
             * Returns the version associated to this alias: paimon (0.8.0)
             * If the version is a rich version and that its not expressible as a
             * single version string, then an empty string is returned.
             * This version was declared in catalog libs.versions.toml
             */
            public Provider<String> getPaimon() { return getVersion("paimon"); }

            /**
             * Returns the version associated to this alias: postgresql (42.6.0)
             * If the version is a rich version and that its not expressible as a
             * single version string, then an empty string is returned.
             * This version was declared in catalog libs.versions.toml
             */
            public Provider<String> getPostgresql() { return getVersion("postgresql"); }

            /**
             * Returns the version associated to this alias: prometheus (0.16.0)
             * If the version is a rich version and that its not expressible as a
             * single version string, then an empty string is returned.
             * This version was declared in catalog libs.versions.toml
             */
            public Provider<String> getPrometheus() { return getVersion("prometheus"); }

            /**
             * Returns the version associated to this alias: ranger (2.4.0)
             * If the version is a rich version and that its not expressible as a
             * single version string, then an empty string is returned.
             * This version was declared in catalog libs.versions.toml
             */
            public Provider<String> getRanger() { return getVersion("ranger"); }

            /**
             * Returns the version associated to this alias: rauschig (1.2.0)
             * If the version is a rich version and that its not expressible as a
             * single version string, then an empty string is returned.
             * This version was declared in catalog libs.versions.toml
             */
            public Provider<String> getRauschig() { return getVersion("rauschig"); }

            /**
             * Returns the version associated to this alias: rome (1.0)
             * If the version is a rich version and that its not expressible as a
             * single version string, then an empty string is returned.
             * This version was declared in catalog libs.versions.toml
             */
            public Provider<String> getRome() { return getVersion("rome"); }

            /**
             * Returns the version associated to this alias: selenium (3.141.59)
             * If the version is a rich version and that its not expressible as a
             * single version string, then an empty string is returned.
             * This version was declared in catalog libs.versions.toml
             */
            public Provider<String> getSelenium() { return getVersion("selenium"); }

            /**
             * Returns the version associated to this alias: servlet (3.1.0)
             * If the version is a rich version and that its not expressible as a
             * single version string, then an empty string is returned.
             * This version was declared in catalog libs.versions.toml
             */
            public Provider<String> getServlet() { return getVersion("servlet"); }

            /**
             * Returns the version associated to this alias: slf4j (2.0.16)
             * If the version is a rich version and that its not expressible as a
             * single version string, then an empty string is returned.
             * This version was declared in catalog libs.versions.toml
             */
            public Provider<String> getSlf4j() { return getVersion("slf4j"); }

            /**
             * Returns the version associated to this alias: spark33 (3.3.4)
             * If the version is a rich version and that its not expressible as a
             * single version string, then an empty string is returned.
             * This version was declared in catalog libs.versions.toml
             */
            public Provider<String> getSpark33() { return getVersion("spark33"); }

            /**
             * Returns the version associated to this alias: spark34 (3.4.3)
             * If the version is a rich version and that its not expressible as a
             * single version string, then an empty string is returned.
             * This version was declared in catalog libs.versions.toml
             */
            public Provider<String> getSpark34() { return getVersion("spark34"); }

            /**
             * Returns the version associated to this alias: spark35 (3.5.1)
             * If the version is a rich version and that its not expressible as a
             * single version string, then an empty string is returned.
             * This version was declared in catalog libs.versions.toml
             */
            public Provider<String> getSpark35() { return getVersion("spark35"); }

            /**
             * Returns the version associated to this alias: testcontainers (1.20.6)
             * If the version is a rich version and that its not expressible as a
             * single version string, then an empty string is returned.
             * This version was declared in catalog libs.versions.toml
             */
            public Provider<String> getTestcontainers() { return getVersion("testcontainers"); }

            /**
             * Returns the version associated to this alias: thrift (0.12.0)
             * If the version is a rich version and that its not expressible as a
             * single version string, then an empty string is returned.
             * This version was declared in catalog libs.versions.toml
             */
            public Provider<String> getThrift() { return getVersion("thrift"); }

            /**
             * Returns the version associated to this alias: trino (435)
             * If the version is a rich version and that its not expressible as a
             * single version string, then an empty string is returned.
             * This version was declared in catalog libs.versions.toml
             */
            public Provider<String> getTrino() { return getVersion("trino"); }

        /**
         * Returns the group of versions at versions.airlift
         */
        public AirliftVersionAccessors getAirlift() {
            return vaccForAirliftVersionAccessors;
        }

        /**
         * Returns the group of versions at versions.aliyun
         */
        public AliyunVersionAccessors getAliyun() {
            return vaccForAliyunVersionAccessors;
        }

        /**
         * Returns the group of versions at versions.azure
         */
        public AzureVersionAccessors getAzure() {
            return vaccForAzureVersionAccessors;
        }

        /**
         * Returns the group of versions at versions.commons
         */
        public CommonsVersionAccessors getCommons() {
            return vaccForCommonsVersionAccessors;
        }

        /**
         * Returns the group of versions at versions.concurrent
         */
        public ConcurrentVersionAccessors getConcurrent() {
            return vaccForConcurrentVersionAccessors;
        }

        /**
         * Returns the group of versions at versions.datanucleus
         */
        public DatanucleusVersionAccessors getDatanucleus() {
            return vaccForDatanucleusVersionAccessors;
        }

        /**
         * Returns the group of versions at versions.error
         */
        public ErrorVersionAccessors getError() {
            return vaccForErrorVersionAccessors;
        }

        /**
         * Returns the group of versions at versions.google
         */
        public GoogleVersionAccessors getGoogle() {
            return vaccForGoogleVersionAccessors;
        }

        /**
         * Returns the group of versions at versions.gradle
         */
        public GradleVersionAccessors getGradle() {
            return vaccForGradleVersionAccessors;
        }

        /**
         * Returns the group of versions at versions.hadoop
         */
        public HadoopVersionAccessors getHadoop() {
            return vaccForHadoopVersionAccessors;
        }

        /**
         * Returns the group of versions at versions.hadoop3
         */
        public Hadoop3VersionAccessors getHadoop3() {
            return vaccForHadoop3VersionAccessors;
        }

        /**
         * Returns the group of versions at versions.htrace
         */
        public HtraceVersionAccessors getHtrace() {
            return vaccForHtraceVersionAccessors;
        }

        /**
         * Returns the group of versions at versions.immutables
         */
        public ImmutablesVersionAccessors getImmutables() {
            return vaccForImmutablesVersionAccessors;
        }

        /**
         * Returns the group of versions at versions.jakarta
         */
        public JakartaVersionAccessors getJakarta() {
            return vaccForJakartaVersionAccessors;
        }

        /**
         * Returns the group of versions at versions.javax
         */
        public JavaxVersionAccessors getJavax() {
            return vaccForJavaxVersionAccessors;
        }

        /**
         * Returns the group of versions at versions.jmh
         */
        public JmhVersionAccessors getJmh() {
            return vaccForJmhVersionAccessors;
        }

        /**
         * Returns the group of versions at versions.micrometer
         */
        public MicrometerVersionAccessors getMicrometer() {
            return vaccForMicrometerVersionAccessors;
        }

        /**
         * Returns the group of versions at versions.nimbus
         */
        public NimbusVersionAccessors getNimbus() {
            return vaccForNimbusVersionAccessors;
        }

        /**
         * Returns the group of versions at versions.node
         */
        public NodeVersionAccessors getNode() {
            return vaccForNodeVersionAccessors;
        }

        /**
         * Returns the group of versions at versions.publish
         */
        public PublishVersionAccessors getPublish() {
            return vaccForPublishVersionAccessors;
        }

        /**
         * Returns the group of versions at versions.rat
         */
        public RatVersionAccessors getRat() {
            return vaccForRatVersionAccessors;
        }

        /**
         * Returns the group of versions at versions.reactor
         */
        public ReactorVersionAccessors getReactor() {
            return vaccForReactorVersionAccessors;
        }

        /**
         * Returns the group of versions at versions.scala
         */
        public ScalaVersionAccessors getScala() {
            return vaccForScalaVersionAccessors;
        }

        /**
         * Returns the group of versions at versions.shadow
         */
        public ShadowVersionAccessors getShadow() {
            return vaccForShadowVersionAccessors;
        }

        /**
         * Returns the group of versions at versions.spotless
         */
        public SpotlessVersionAccessors getSpotless() {
            return vaccForSpotlessVersionAccessors;
        }

        /**
         * Returns the group of versions at versions.sqlite
         */
        public SqliteVersionAccessors getSqlite() {
            return vaccForSqliteVersionAccessors;
        }

        /**
         * Returns the group of versions at versions.sun
         */
        public SunVersionAccessors getSun() {
            return vaccForSunVersionAccessors;
        }

        /**
         * Returns the group of versions at versions.woodstox
         */
        public WoodstoxVersionAccessors getWoodstox() {
            return vaccForWoodstoxVersionAccessors;
        }

    }

    public static class AirliftVersionAccessors extends VersionFactory  {

        public AirliftVersionAccessors(ProviderFactory providers, DefaultVersionCatalog config) { super(providers, config); }

            /**
             * Returns the version associated to this alias: airlift.json (237)
             * If the version is a rich version and that its not expressible as a
             * single version string, then an empty string is returned.
             * This version was declared in catalog libs.versions.toml
             */
            public Provider<String> getJson() { return getVersion("airlift.json"); }

            /**
             * Returns the version associated to this alias: airlift.resolver (1.6)
             * If the version is a rich version and that its not expressible as a
             * single version string, then an empty string is returned.
             * This version was declared in catalog libs.versions.toml
             */
            public Provider<String> getResolver() { return getVersion("airlift.resolver"); }

    }

    public static class AliyunVersionAccessors extends VersionFactory  {

        public AliyunVersionAccessors(ProviderFactory providers, DefaultVersionCatalog config) { super(providers, config); }

            /**
             * Returns the version associated to this alias: aliyun.credentials (0.3.12)
             * If the version is a rich version and that its not expressible as a
             * single version string, then an empty string is returned.
             * This version was declared in catalog libs.versions.toml
             */
            public Provider<String> getCredentials() { return getVersion("aliyun.credentials"); }

    }

    public static class AzureVersionAccessors extends VersionFactory  {

        private final AzureStorageVersionAccessors vaccForAzureStorageVersionAccessors = new AzureStorageVersionAccessors(providers, config);
        public AzureVersionAccessors(ProviderFactory providers, DefaultVersionCatalog config) { super(providers, config); }

            /**
             * Returns the version associated to this alias: azure.identity (1.13.1)
             * If the version is a rich version and that its not expressible as a
             * single version string, then an empty string is returned.
             * This version was declared in catalog libs.versions.toml
             */
            public Provider<String> getIdentity() { return getVersion("azure.identity"); }

        /**
         * Returns the group of versions at versions.azure.storage
         */
        public AzureStorageVersionAccessors getStorage() {
            return vaccForAzureStorageVersionAccessors;
        }

    }

    public static class AzureStorageVersionAccessors extends VersionFactory  {

        private final AzureStorageFileVersionAccessors vaccForAzureStorageFileVersionAccessors = new AzureStorageFileVersionAccessors(providers, config);
        public AzureStorageVersionAccessors(ProviderFactory providers, DefaultVersionCatalog config) { super(providers, config); }

        /**
         * Returns the group of versions at versions.azure.storage.file
         */
        public AzureStorageFileVersionAccessors getFile() {
            return vaccForAzureStorageFileVersionAccessors;
        }

    }

    public static class AzureStorageFileVersionAccessors extends VersionFactory  {

        public AzureStorageFileVersionAccessors(ProviderFactory providers, DefaultVersionCatalog config) { super(providers, config); }

            /**
             * Returns the version associated to this alias: azure.storage.file.datalake (12.20.0)
             * If the version is a rich version and that its not expressible as a
             * single version string, then an empty string is returned.
             * This version was declared in catalog libs.versions.toml
             */
            public Provider<String> getDatalake() { return getVersion("azure.storage.file.datalake"); }

    }

    public static class CommonsVersionAccessors extends VersionFactory  {

        private final CommonsCliVersionAccessors vaccForCommonsCliVersionAccessors = new CommonsCliVersionAccessors(providers, config);
        public CommonsVersionAccessors(ProviderFactory providers, DefaultVersionCatalog config) { super(providers, config); }

            /**
             * Returns the version associated to this alias: commons.collections3 (3.2.2)
             * If the version is a rich version and that its not expressible as a
             * single version string, then an empty string is returned.
             * This version was declared in catalog libs.versions.toml
             */
            public Provider<String> getCollections3() { return getVersion("commons.collections3"); }

            /**
             * Returns the version associated to this alias: commons.collections4 (4.4)
             * If the version is a rich version and that its not expressible as a
             * single version string, then an empty string is returned.
             * This version was declared in catalog libs.versions.toml
             */
            public Provider<String> getCollections4() { return getVersion("commons.collections4"); }

            /**
             * Returns the version associated to this alias: commons.configuration1 (1.6)
             * If the version is a rich version and that its not expressible as a
             * single version string, then an empty string is returned.
             * This version was declared in catalog libs.versions.toml
             */
            public Provider<String> getConfiguration1() { return getVersion("commons.configuration1"); }

            /**
             * Returns the version associated to this alias: commons.csv (1.12.0)
             * If the version is a rich version and that its not expressible as a
             * single version string, then an empty string is returned.
             * This version was declared in catalog libs.versions.toml
             */
            public Provider<String> getCsv() { return getVersion("commons.csv"); }

            /**
             * Returns the version associated to this alias: commons.dbcp2 (2.11.0)
             * If the version is a rich version and that its not expressible as a
             * single version string, then an empty string is returned.
             * This version was declared in catalog libs.versions.toml
             */
            public Provider<String> getDbcp2() { return getVersion("commons.dbcp2"); }

            /**
             * Returns the version associated to this alias: commons.io (2.18.0)
             * If the version is a rich version and that its not expressible as a
             * single version string, then an empty string is returned.
             * This version was declared in catalog libs.versions.toml
             */
            public Provider<String> getIo() { return getVersion("commons.io"); }

            /**
             * Returns the version associated to this alias: commons.lang (2.6)
             * If the version is a rich version and that its not expressible as a
             * single version string, then an empty string is returned.
             * This version was declared in catalog libs.versions.toml
             */
            public Provider<String> getLang() { return getVersion("commons.lang"); }

            /**
             * Returns the version associated to this alias: commons.lang3 (3.14.0)
             * If the version is a rich version and that its not expressible as a
             * single version string, then an empty string is returned.
             * This version was declared in catalog libs.versions.toml
             */
            public Provider<String> getLang3() { return getVersion("commons.lang3"); }

            /**
             * Returns the version associated to this alias: commons.logging (1.3.5)
             * If the version is a rich version and that its not expressible as a
             * single version string, then an empty string is returned.
             * This version was declared in catalog libs.versions.toml
             */
            public Provider<String> getLogging() { return getVersion("commons.logging"); }

        /**
         * Returns the group of versions at versions.commons.cli
         */
        public CommonsCliVersionAccessors getCli() {
            return vaccForCommonsCliVersionAccessors;
        }

    }

    public static class CommonsCliVersionAccessors extends VersionFactory  implements VersionNotationSupplier {

        public CommonsCliVersionAccessors(ProviderFactory providers, DefaultVersionCatalog config) { super(providers, config); }

        /**
         * Returns the version associated to this alias: commons.cli (1.2)
         * If the version is a rich version and that its not expressible as a
         * single version string, then an empty string is returned.
         * This version was declared in catalog libs.versions.toml
         */
        public Provider<String> asProvider() { return getVersion("commons.cli"); }

            /**
             * Returns the version associated to this alias: commons.cli.new (1.9.0)
             * If the version is a rich version and that its not expressible as a
             * single version string, then an empty string is returned.
             * This version was declared in catalog libs.versions.toml
             */
            public Provider<String> getNew() { return getVersion("commons.cli.new"); }

    }

    public static class ConcurrentVersionAccessors extends VersionFactory  {

        public ConcurrentVersionAccessors(ProviderFactory providers, DefaultVersionCatalog config) { super(providers, config); }

            /**
             * Returns the version associated to this alias: concurrent.trees (2.6.0)
             * If the version is a rich version and that its not expressible as a
             * single version string, then an empty string is returned.
             * This version was declared in catalog libs.versions.toml
             */
            public Provider<String> getTrees() { return getVersion("concurrent.trees"); }

    }

    public static class DatanucleusVersionAccessors extends VersionFactory  {

        private final DatanucleusApiVersionAccessors vaccForDatanucleusApiVersionAccessors = new DatanucleusApiVersionAccessors(providers, config);
        public DatanucleusVersionAccessors(ProviderFactory providers, DefaultVersionCatalog config) { super(providers, config); }

            /**
             * Returns the version associated to this alias: datanucleus.core (4.1.17)
             * If the version is a rich version and that its not expressible as a
             * single version string, then an empty string is returned.
             * This version was declared in catalog libs.versions.toml
             */
            public Provider<String> getCore() { return getVersion("datanucleus.core"); }

            /**
             * Returns the version associated to this alias: datanucleus.jdo (3.2.0-m3)
             * If the version is a rich version and that its not expressible as a
             * single version string, then an empty string is returned.
             * This version was declared in catalog libs.versions.toml
             */
            public Provider<String> getJdo() { return getVersion("datanucleus.jdo"); }

            /**
             * Returns the version associated to this alias: datanucleus.rdbms (4.1.19)
             * If the version is a rich version and that its not expressible as a
             * single version string, then an empty string is returned.
             * This version was declared in catalog libs.versions.toml
             */
            public Provider<String> getRdbms() { return getVersion("datanucleus.rdbms"); }

        /**
         * Returns the group of versions at versions.datanucleus.api
         */
        public DatanucleusApiVersionAccessors getApi() {
            return vaccForDatanucleusApiVersionAccessors;
        }

    }

    public static class DatanucleusApiVersionAccessors extends VersionFactory  {

        public DatanucleusApiVersionAccessors(ProviderFactory providers, DefaultVersionCatalog config) { super(providers, config); }

            /**
             * Returns the version associated to this alias: datanucleus.api.jdo (4.2.4)
             * If the version is a rich version and that its not expressible as a
             * single version string, then an empty string is returned.
             * This version was declared in catalog libs.versions.toml
             */
            public Provider<String> getJdo() { return getVersion("datanucleus.api.jdo"); }

    }

    public static class ErrorVersionAccessors extends VersionFactory  {

        public ErrorVersionAccessors(ProviderFactory providers, DefaultVersionCatalog config) { super(providers, config); }

            /**
             * Returns the version associated to this alias: error.prone (3.1.0)
             * If the version is a rich version and that its not expressible as a
             * single version string, then an empty string is returned.
             * This version was declared in catalog libs.versions.toml
             */
            public Provider<String> getProne() { return getVersion("error.prone"); }

    }

    public static class GoogleVersionAccessors extends VersionFactory  {

        public GoogleVersionAccessors(ProviderFactory providers, DefaultVersionCatalog config) { super(providers, config); }

            /**
             * Returns the version associated to this alias: google.auth (1.28.0)
             * If the version is a rich version and that its not expressible as a
             * single version string, then an empty string is returned.
             * This version was declared in catalog libs.versions.toml
             */
            public Provider<String> getAuth() { return getVersion("google.auth"); }

    }

    public static class GradleVersionAccessors extends VersionFactory  {

        private final GradleExtensionsVersionAccessors vaccForGradleExtensionsVersionAccessors = new GradleExtensionsVersionAccessors(providers, config);
        public GradleVersionAccessors(ProviderFactory providers, DefaultVersionCatalog config) { super(providers, config); }

        /**
         * Returns the group of versions at versions.gradle.extensions
         */
        public GradleExtensionsVersionAccessors getExtensions() {
            return vaccForGradleExtensionsVersionAccessors;
        }

    }

    public static class GradleExtensionsVersionAccessors extends VersionFactory  {

        public GradleExtensionsVersionAccessors(ProviderFactory providers, DefaultVersionCatalog config) { super(providers, config); }

            /**
             * Returns the version associated to this alias: gradle.extensions.plugin (1.74)
             * If the version is a rich version and that its not expressible as a
             * single version string, then an empty string is returned.
             * This version was declared in catalog libs.versions.toml
             */
            public Provider<String> getPlugin() { return getVersion("gradle.extensions.plugin"); }

    }

    public static class HadoopVersionAccessors extends VersionFactory  {

        public HadoopVersionAccessors(ProviderFactory providers, DefaultVersionCatalog config) { super(providers, config); }

            /**
             * Returns the version associated to this alias: hadoop.minikdc (3.3.1)
             * If the version is a rich version and that its not expressible as a
             * single version string, then an empty string is returned.
             * This version was declared in catalog libs.versions.toml
             */
            public Provider<String> getMinikdc() { return getVersion("hadoop.minikdc"); }

    }

    public static class Hadoop3VersionAccessors extends VersionFactory  implements VersionNotationSupplier {

        public Hadoop3VersionAccessors(ProviderFactory providers, DefaultVersionCatalog config) { super(providers, config); }

        /**
         * Returns the version associated to this alias: hadoop3 (3.3.1)
         * If the version is a rich version and that its not expressible as a
         * single version string, then an empty string is returned.
         * This version was declared in catalog libs.versions.toml
         */
        public Provider<String> asProvider() { return getVersion("hadoop3"); }

            /**
             * Returns the version associated to this alias: hadoop3.abs (3.3.1)
             * If the version is a rich version and that its not expressible as a
             * single version string, then an empty string is returned.
             * This version was declared in catalog libs.versions.toml
             */
            public Provider<String> getAbs() { return getVersion("hadoop3.abs"); }

            /**
             * Returns the version associated to this alias: hadoop3.aliyun (3.3.1)
             * If the version is a rich version and that its not expressible as a
             * single version string, then an empty string is returned.
             * This version was declared in catalog libs.versions.toml
             */
            public Provider<String> getAliyun() { return getVersion("hadoop3.aliyun"); }

            /**
             * Returns the version associated to this alias: hadoop3.gcs (1.9.4-hadoop3)
             * If the version is a rich version and that its not expressible as a
             * single version string, then an empty string is returned.
             * This version was declared in catalog libs.versions.toml
             */
            public Provider<String> getGcs() { return getVersion("hadoop3.gcs"); }

    }

    public static class HtraceVersionAccessors extends VersionFactory  {

        public HtraceVersionAccessors(ProviderFactory providers, DefaultVersionCatalog config) { super(providers, config); }

            /**
             * Returns the version associated to this alias: htrace.core4 (4.1.0-incubating)
             * If the version is a rich version and that its not expressible as a
             * single version string, then an empty string is returned.
             * This version was declared in catalog libs.versions.toml
             */
            public Provider<String> getCore4() { return getVersion("htrace.core4"); }

    }

    public static class ImmutablesVersionAccessors extends VersionFactory  {

        public ImmutablesVersionAccessors(ProviderFactory providers, DefaultVersionCatalog config) { super(providers, config); }

            /**
             * Returns the version associated to this alias: immutables.value (2.10.1)
             * If the version is a rich version and that its not expressible as a
             * single version string, then an empty string is returned.
             * This version was declared in catalog libs.versions.toml
             */
            public Provider<String> getValue() { return getVersion("immutables.value"); }

    }

    public static class JakartaVersionAccessors extends VersionFactory  {

        public JakartaVersionAccessors(ProviderFactory providers, DefaultVersionCatalog config) { super(providers, config); }

            /**
             * Returns the version associated to this alias: jakarta.validation (2.0.2)
             * If the version is a rich version and that its not expressible as a
             * single version string, then an empty string is returned.
             * This version was declared in catalog libs.versions.toml
             */
            public Provider<String> getValidation() { return getVersion("jakarta.validation"); }

    }

    public static class JavaxVersionAccessors extends VersionFactory  {

        private final JavaxJaxbVersionAccessors vaccForJavaxJaxbVersionAccessors = new JavaxJaxbVersionAccessors(providers, config);
        private final JavaxWsVersionAccessors vaccForJavaxWsVersionAccessors = new JavaxWsVersionAccessors(providers, config);
        public JavaxVersionAccessors(ProviderFactory providers, DefaultVersionCatalog config) { super(providers, config); }

        /**
         * Returns the group of versions at versions.javax.jaxb
         */
        public JavaxJaxbVersionAccessors getJaxb() {
            return vaccForJavaxJaxbVersionAccessors;
        }

        /**
         * Returns the group of versions at versions.javax.ws
         */
        public JavaxWsVersionAccessors getWs() {
            return vaccForJavaxWsVersionAccessors;
        }

    }

    public static class JavaxJaxbVersionAccessors extends VersionFactory  {

        public JavaxJaxbVersionAccessors(ProviderFactory providers, DefaultVersionCatalog config) { super(providers, config); }

            /**
             * Returns the version associated to this alias: javax.jaxb.api (2.3.1)
             * If the version is a rich version and that its not expressible as a
             * single version string, then an empty string is returned.
             * This version was declared in catalog libs.versions.toml
             */
            public Provider<String> getApi() { return getVersion("javax.jaxb.api"); }

    }

    public static class JavaxWsVersionAccessors extends VersionFactory  {

        private final JavaxWsRsVersionAccessors vaccForJavaxWsRsVersionAccessors = new JavaxWsRsVersionAccessors(providers, config);
        public JavaxWsVersionAccessors(ProviderFactory providers, DefaultVersionCatalog config) { super(providers, config); }

        /**
         * Returns the group of versions at versions.javax.ws.rs
         */
        public JavaxWsRsVersionAccessors getRs() {
            return vaccForJavaxWsRsVersionAccessors;
        }

    }

    public static class JavaxWsRsVersionAccessors extends VersionFactory  {

        public JavaxWsRsVersionAccessors(ProviderFactory providers, DefaultVersionCatalog config) { super(providers, config); }

            /**
             * Returns the version associated to this alias: javax.ws.rs.api (2.1.1)
             * If the version is a rich version and that its not expressible as a
             * single version string, then an empty string is returned.
             * This version was declared in catalog libs.versions.toml
             */
            public Provider<String> getApi() { return getVersion("javax.ws.rs.api"); }

    }

    public static class JmhVersionAccessors extends VersionFactory  implements VersionNotationSupplier {

        public JmhVersionAccessors(ProviderFactory providers, DefaultVersionCatalog config) { super(providers, config); }

        /**
         * Returns the version associated to this alias: jmh (1.37)
         * If the version is a rich version and that its not expressible as a
         * single version string, then an empty string is returned.
         * This version was declared in catalog libs.versions.toml
         */
        public Provider<String> asProvider() { return getVersion("jmh"); }

            /**
             * Returns the version associated to this alias: jmh.plugin (0.7.3)
             * If the version is a rich version and that its not expressible as a
             * single version string, then an empty string is returned.
             * This version was declared in catalog libs.versions.toml
             */
            public Provider<String> getPlugin() { return getVersion("jmh.plugin"); }

    }

    public static class MicrometerVersionAccessors extends VersionFactory  {

        public MicrometerVersionAccessors(ProviderFactory providers, DefaultVersionCatalog config) { super(providers, config); }

            /**
             * Returns the version associated to this alias: micrometer.core (1.12.2)
             * If the version is a rich version and that its not expressible as a
             * single version string, then an empty string is returned.
             * This version was declared in catalog libs.versions.toml
             */
            public Provider<String> getCore() { return getVersion("micrometer.core"); }

    }

    public static class NimbusVersionAccessors extends VersionFactory  {

        private final NimbusJoseVersionAccessors vaccForNimbusJoseVersionAccessors = new NimbusJoseVersionAccessors(providers, config);
        public NimbusVersionAccessors(ProviderFactory providers, DefaultVersionCatalog config) { super(providers, config); }

        /**
         * Returns the group of versions at versions.nimbus.jose
         */
        public NimbusJoseVersionAccessors getJose() {
            return vaccForNimbusJoseVersionAccessors;
        }

    }

    public static class NimbusJoseVersionAccessors extends VersionFactory  {

        public NimbusJoseVersionAccessors(ProviderFactory providers, DefaultVersionCatalog config) { super(providers, config); }

            /**
             * Returns the version associated to this alias: nimbus.jose.jwt (9.37.3)
             * If the version is a rich version and that its not expressible as a
             * single version string, then an empty string is returned.
             * This version was declared in catalog libs.versions.toml
             */
            public Provider<String> getJwt() { return getVersion("nimbus.jose.jwt"); }

    }

    public static class NodeVersionAccessors extends VersionFactory  {

        public NodeVersionAccessors(ProviderFactory providers, DefaultVersionCatalog config) { super(providers, config); }

            /**
             * Returns the version associated to this alias: node.plugin (7.0.1)
             * If the version is a rich version and that its not expressible as a
             * single version string, then an empty string is returned.
             * This version was declared in catalog libs.versions.toml
             */
            public Provider<String> getPlugin() { return getVersion("node.plugin"); }

    }

    public static class PublishVersionAccessors extends VersionFactory  {

        public PublishVersionAccessors(ProviderFactory providers, DefaultVersionCatalog config) { super(providers, config); }

            /**
             * Returns the version associated to this alias: publish.plugin (1.2.0)
             * If the version is a rich version and that its not expressible as a
             * single version string, then an empty string is returned.
             * This version was declared in catalog libs.versions.toml
             */
            public Provider<String> getPlugin() { return getVersion("publish.plugin"); }

    }

    public static class RatVersionAccessors extends VersionFactory  {

        public RatVersionAccessors(ProviderFactory providers, DefaultVersionCatalog config) { super(providers, config); }

            /**
             * Returns the version associated to this alias: rat.plugin (0.8.0)
             * If the version is a rich version and that its not expressible as a
             * single version string, then an empty string is returned.
             * This version was declared in catalog libs.versions.toml
             */
            public Provider<String> getPlugin() { return getVersion("rat.plugin"); }

    }

    public static class ReactorVersionAccessors extends VersionFactory  {

        private final ReactorNettyVersionAccessors vaccForReactorNettyVersionAccessors = new ReactorNettyVersionAccessors(providers, config);
        public ReactorVersionAccessors(ProviderFactory providers, DefaultVersionCatalog config) { super(providers, config); }

        /**
         * Returns the group of versions at versions.reactor.netty
         */
        public ReactorNettyVersionAccessors getNetty() {
            return vaccForReactorNettyVersionAccessors;
        }

    }

    public static class ReactorNettyVersionAccessors extends VersionFactory  {

        public ReactorNettyVersionAccessors(ProviderFactory providers, DefaultVersionCatalog config) { super(providers, config); }

            /**
             * Returns the version associated to this alias: reactor.netty.core (1.2.1)
             * If the version is a rich version and that its not expressible as a
             * single version string, then an empty string is returned.
             * This version was declared in catalog libs.versions.toml
             */
            public Provider<String> getCore() { return getVersion("reactor.netty.core"); }

            /**
             * Returns the version associated to this alias: reactor.netty.http (1.2.1)
             * If the version is a rich version and that its not expressible as a
             * single version string, then an empty string is returned.
             * This version was declared in catalog libs.versions.toml
             */
            public Provider<String> getHttp() { return getVersion("reactor.netty.http"); }

    }

    public static class ScalaVersionAccessors extends VersionFactory  {

        private final ScalaCollectionVersionAccessors vaccForScalaCollectionVersionAccessors = new ScalaCollectionVersionAccessors(providers, config);
        private final ScalaJavaVersionAccessors vaccForScalaJavaVersionAccessors = new ScalaJavaVersionAccessors(providers, config);
        public ScalaVersionAccessors(ProviderFactory providers, DefaultVersionCatalog config) { super(providers, config); }

        /**
         * Returns the group of versions at versions.scala.collection
         */
        public ScalaCollectionVersionAccessors getCollection() {
            return vaccForScalaCollectionVersionAccessors;
        }

        /**
         * Returns the group of versions at versions.scala.java
         */
        public ScalaJavaVersionAccessors getJava() {
            return vaccForScalaJavaVersionAccessors;
        }

    }

    public static class ScalaCollectionVersionAccessors extends VersionFactory  {

        public ScalaCollectionVersionAccessors(ProviderFactory providers, DefaultVersionCatalog config) { super(providers, config); }

            /**
             * Returns the version associated to this alias: scala.collection.compat (2.7.0)
             * If the version is a rich version and that its not expressible as a
             * single version string, then an empty string is returned.
             * This version was declared in catalog libs.versions.toml
             */
            public Provider<String> getCompat() { return getVersion("scala.collection.compat"); }

    }

    public static class ScalaJavaVersionAccessors extends VersionFactory  {

        public ScalaJavaVersionAccessors(ProviderFactory providers, DefaultVersionCatalog config) { super(providers, config); }

            /**
             * Returns the version associated to this alias: scala.java.compat (1.0.2)
             * If the version is a rich version and that its not expressible as a
             * single version string, then an empty string is returned.
             * This version was declared in catalog libs.versions.toml
             */
            public Provider<String> getCompat() { return getVersion("scala.java.compat"); }

    }

    public static class ShadowVersionAccessors extends VersionFactory  {

        public ShadowVersionAccessors(ProviderFactory providers, DefaultVersionCatalog config) { super(providers, config); }

            /**
             * Returns the version associated to this alias: shadow.plugin (8.1.1)
             * If the version is a rich version and that its not expressible as a
             * single version string, then an empty string is returned.
             * This version was declared in catalog libs.versions.toml
             */
            public Provider<String> getPlugin() { return getVersion("shadow.plugin"); }

    }

    public static class SpotlessVersionAccessors extends VersionFactory  {

        public SpotlessVersionAccessors(ProviderFactory providers, DefaultVersionCatalog config) { super(providers, config); }

            /**
             * Returns the version associated to this alias: spotless.plugin (6.11.0)
             * If the version is a rich version and that its not expressible as a
             * single version string, then an empty string is returned.
             * This version was declared in catalog libs.versions.toml
             */
            public Provider<String> getPlugin() { return getVersion("spotless.plugin"); }

    }

    public static class SqliteVersionAccessors extends VersionFactory  {

        public SqliteVersionAccessors(ProviderFactory providers, DefaultVersionCatalog config) { super(providers, config); }

            /**
             * Returns the version associated to this alias: sqlite.jdbc (3.42.0.0)
             * If the version is a rich version and that its not expressible as a
             * single version string, then an empty string is returned.
             * This version was declared in catalog libs.versions.toml
             */
            public Provider<String> getJdbc() { return getVersion("sqlite.jdbc"); }

    }

    public static class SunVersionAccessors extends VersionFactory  {

        private final SunActivationVersionAccessors vaccForSunActivationVersionAccessors = new SunActivationVersionAccessors(providers, config);
        public SunVersionAccessors(ProviderFactory providers, DefaultVersionCatalog config) { super(providers, config); }

        /**
         * Returns the group of versions at versions.sun.activation
         */
        public SunActivationVersionAccessors getActivation() {
            return vaccForSunActivationVersionAccessors;
        }

    }

    public static class SunActivationVersionAccessors extends VersionFactory  {

        public SunActivationVersionAccessors(ProviderFactory providers, DefaultVersionCatalog config) { super(providers, config); }

            /**
             * Returns the version associated to this alias: sun.activation.version (1.2.0)
             * If the version is a rich version and that its not expressible as a
             * single version string, then an empty string is returned.
             * This version was declared in catalog libs.versions.toml
             */
            public Provider<String> getVersion() { return getVersion("sun.activation.version"); }

    }

    public static class WoodstoxVersionAccessors extends VersionFactory  {

        public WoodstoxVersionAccessors(ProviderFactory providers, DefaultVersionCatalog config) { super(providers, config); }

            /**
             * Returns the version associated to this alias: woodstox.core (5.3.0)
             * If the version is a rich version and that its not expressible as a
             * single version string, then an empty string is returned.
             * This version was declared in catalog libs.versions.toml
             */
            public Provider<String> getCore() { return getVersion("woodstox.core"); }

    }

    public static class BundleAccessors extends BundleFactory {

        public BundleAccessors(ObjectFactory objects, ProviderFactory providers, DefaultVersionCatalog config, ImmutableAttributesFactory attributesFactory, CapabilityNotationParser capabilityNotationParser) { super(objects, providers, config, attributesFactory, capabilityNotationParser); }

            /**
             * Creates a dependency bundle provider for iceberg which is an aggregate for the following dependencies:
             * <ul>
             *    <li>org.apache.iceberg:iceberg-core</li>
             *    <li>org.apache.iceberg:iceberg-api</li>
             * </ul>
             * This bundle was declared in catalog libs.versions.toml
             */
            public Provider<ExternalModuleDependencyBundle> getIceberg() {
                return createBundle("iceberg");
            }

            /**
             * Creates a dependency bundle provider for jersey which is an aggregate for the following dependencies:
             * <ul>
             *    <li>org.glassfish.jersey.core:jersey-server</li>
             *    <li>org.glassfish.jersey.containers:jersey-container-servlet-core</li>
             *    <li>org.glassfish.jersey.containers:jersey-container-jetty-http</li>
             *    <li>org.glassfish.jersey.media:jersey-media-json-jackson</li>
             *    <li>org.glassfish.jersey.inject:jersey-hk2</li>
             * </ul>
             * This bundle was declared in catalog libs.versions.toml
             */
            public Provider<ExternalModuleDependencyBundle> getJersey() {
                return createBundle("jersey");
            }

            /**
             * Creates a dependency bundle provider for jetty which is an aggregate for the following dependencies:
             * <ul>
             *    <li>org.eclipse.jetty:jetty-server</li>
             *    <li>org.eclipse.jetty:jetty-servlet</li>
             *    <li>org.eclipse.jetty:jetty-webapp</li>
             *    <li>org.eclipse.jetty:jetty-servlets</li>
             * </ul>
             * This bundle was declared in catalog libs.versions.toml
             */
            public Provider<ExternalModuleDependencyBundle> getJetty() {
                return createBundle("jetty");
            }

            /**
             * Creates a dependency bundle provider for jwt which is an aggregate for the following dependencies:
             * <ul>
             *    <li>io.jsonwebtoken:jjwt-api</li>
             *    <li>io.jsonwebtoken:jjwt-impl</li>
             *    <li>io.jsonwebtoken:jjwt-gson</li>
             * </ul>
             * This bundle was declared in catalog libs.versions.toml
             */
            public Provider<ExternalModuleDependencyBundle> getJwt() {
                return createBundle("jwt");
            }

            /**
             * Creates a dependency bundle provider for kerby which is an aggregate for the following dependencies:
             * <ul>
             *    <li>org.apache.kerby:kerb-core</li>
             *    <li>org.apache.kerby:kerb-simplekdc</li>
             * </ul>
             * This bundle was declared in catalog libs.versions.toml
             */
            public Provider<ExternalModuleDependencyBundle> getKerby() {
                return createBundle("kerby");
            }

            /**
             * Creates a dependency bundle provider for log4j which is an aggregate for the following dependencies:
             * <ul>
             *    <li>org.slf4j:slf4j-api</li>
             *    <li>org.apache.logging.log4j:log4j-slf4j2-impl</li>
             *    <li>org.apache.logging.log4j:log4j-api</li>
             *    <li>org.apache.logging.log4j:log4j-core</li>
             *    <li>org.apache.logging.log4j:log4j-1.2-api</li>
             *    <li>org.apache.logging.log4j:log4j-layout-template-json</li>
             * </ul>
             * This bundle was declared in catalog libs.versions.toml
             */
            public Provider<ExternalModuleDependencyBundle> getLog4j() {
                return createBundle("log4j");
            }

            /**
             * Creates a dependency bundle provider for metrics which is an aggregate for the following dependencies:
             * <ul>
             *    <li>io.dropwizard.metrics:metrics-core</li>
             *    <li>io.dropwizard.metrics:metrics-jersey2</li>
             *    <li>io.dropwizard.metrics:metrics-jvm</li>
             *    <li>io.dropwizard.metrics:metrics-jmx</li>
             *    <li>io.dropwizard.metrics:metrics-servlets</li>
             * </ul>
             * This bundle was declared in catalog libs.versions.toml
             */
            public Provider<ExternalModuleDependencyBundle> getMetrics() {
                return createBundle("metrics");
            }

            /**
             * Creates a dependency bundle provider for paimon which is an aggregate for the following dependencies:
             * <ul>
             *    <li>org.apache.paimon:paimon-core</li>
             *    <li>org.apache.paimon:paimon-format</li>
             *    <li>org.apache.paimon:paimon-hive-catalog</li>
             * </ul>
             * This bundle was declared in catalog libs.versions.toml
             */
            public Provider<ExternalModuleDependencyBundle> getPaimon() {
                return createBundle("paimon");
            }

            /**
             * Creates a dependency bundle provider for prometheus which is an aggregate for the following dependencies:
             * <ul>
             *    <li>io.prometheus:simpleclient_servlet</li>
             *    <li>io.prometheus:simpleclient_dropwizard</li>
             *    <li>io.prometheus:simpleclient</li>
             * </ul>
             * This bundle was declared in catalog libs.versions.toml
             */
            public Provider<ExternalModuleDependencyBundle> getPrometheus() {
                return createBundle("prometheus");
            }

    }

    public static class PluginAccessors extends PluginFactory {
        private final GradlePluginAccessors paccForGradlePluginAccessors = new GradlePluginAccessors(providers, config);

        public PluginAccessors(ProviderFactory providers, DefaultVersionCatalog config) { super(providers, config); }

            /**
             * Creates a plugin provider for bom to the plugin id 'org.cyclonedx.bom'
             * This plugin was declared in catalog libs.versions.toml
             */
            public Provider<PluginDependency> getBom() { return createPlugin("bom"); }

            /**
             * Creates a plugin provider for dependencyLicenseReport to the plugin id 'com.github.jk1.dependency-license-report'
             * This plugin was declared in catalog libs.versions.toml
             */
            public Provider<PluginDependency> getDependencyLicenseReport() { return createPlugin("dependencyLicenseReport"); }

            /**
             * Creates a plugin provider for errorprone to the plugin id 'net.ltgt.errorprone'
             * This plugin was declared in catalog libs.versions.toml
             */
            public Provider<PluginDependency> getErrorprone() { return createPlugin("errorprone"); }

            /**
             * Creates a plugin provider for jcstress to the plugin id 'io.github.reyerizo.gradle.jcstress'
             * This plugin was declared in catalog libs.versions.toml
             */
            public Provider<PluginDependency> getJcstress() { return createPlugin("jcstress"); }

            /**
             * Creates a plugin provider for jmh to the plugin id 'me.champeau.jmh'
             * This plugin was declared in catalog libs.versions.toml
             */
            public Provider<PluginDependency> getJmh() { return createPlugin("jmh"); }

            /**
             * Creates a plugin provider for node to the plugin id 'com.github.node-gradle.node'
             * This plugin was declared in catalog libs.versions.toml
             */
            public Provider<PluginDependency> getNode() { return createPlugin("node"); }

            /**
             * Creates a plugin provider for publish to the plugin id 'io.github.gradle-nexus.publish-plugin'
             * This plugin was declared in catalog libs.versions.toml
             */
            public Provider<PluginDependency> getPublish() { return createPlugin("publish"); }

            /**
             * Creates a plugin provider for rat to the plugin id 'org.nosphere.apache.rat'
             * This plugin was declared in catalog libs.versions.toml
             */
            public Provider<PluginDependency> getRat() { return createPlugin("rat"); }

            /**
             * Creates a plugin provider for shadow to the plugin id 'com.github.johnrengelman.shadow'
             * This plugin was declared in catalog libs.versions.toml
             */
            public Provider<PluginDependency> getShadow() { return createPlugin("shadow"); }

            /**
             * Creates a plugin provider for spotless to the plugin id 'com.diffplug.spotless'
             * This plugin was declared in catalog libs.versions.toml
             */
            public Provider<PluginDependency> getSpotless() { return createPlugin("spotless"); }

            /**
             * Creates a plugin provider for tasktree to the plugin id 'com.dorongold.task-tree'
             * This plugin was declared in catalog libs.versions.toml
             */
            public Provider<PluginDependency> getTasktree() { return createPlugin("tasktree"); }

        /**
         * Returns the group of plugins at plugins.gradle
         */
        public GradlePluginAccessors getGradle() {
            return paccForGradlePluginAccessors;
        }

    }

    public static class GradlePluginAccessors extends PluginFactory {

        public GradlePluginAccessors(ProviderFactory providers, DefaultVersionCatalog config) { super(providers, config); }

            /**
             * Creates a plugin provider for gradle.extensions to the plugin id 'com.github.vlsi.gradle-extensions'
             * This plugin was declared in catalog libs.versions.toml
             */
            public Provider<PluginDependency> getExtensions() { return createPlugin("gradle.extensions"); }

    }

}
