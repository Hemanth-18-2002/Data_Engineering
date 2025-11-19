MicroPartitions:



Micro-partitions(MP's) are immutable files  with data automatically divided into encryoted compressed files while loading data into snowflake tables.



MP's are small, compressed, and immutable storage units containing columnar data. 



Each new arraival data create new micropartition  contains data between 50 MB to 500 MB



snowflake maintains maintains METADATA about rows stored in tables  



METADATA includes min/max values for each column, the number of distinct values, and other properties, which enables efficient query processing. 





As part of MP's creation ,snowflake applys Clustering automatically to distribute data evenly by means of clustering key.



------------------------------------------------------------------------------------------------------------------------------------------------------------



Bulk Data Loading Techniques:



1. Using Internal /extrenal stages

2.using snowpipe for continuous loading



steps for bulk loading



Upload data to a stage (internal or external).

Create File Format to parse the file (delimiter, skip headers, etc.) and A file format defines how your staged data files are structured, encoded, and compressed.


Run COPY Command for Bulk loads data from the stage into the target table.

Parallel Ingestion Snowflake automatically parallelizes loading across compute nodes

Micro-Partition Creation

Commit and Validate



Types of stages in bulk loading 



User stage

Table stage

Normal Internal stage

External stage





 -------------------



Continuous / Automated Loading: Snowpipe 



When bulk loading needs to be continuous (real-time or near real-time):

Use Snowpipe — a continuous data ingestion service that monitors stages and loads new files automatically.



CREATE PIPE my\_pipe

  AS COPY INTO my\_table

  FROM @my\_ext\_stage

  FILE\_FORMAT=(TYPE=CSV)

  ON\_ERROR='CONTINUE';



------------------------------------------------





File format optimizations wrt step2 in bulk data loading:

-----------------------------------------------------------------



File format optimizations is critical in case of 



When loading data from external sources (e.g., S3, Blob, GCS).

When exporting/unloading data for external consumption.





to improve



Load performance (COPY INTO speed)

Query performance (for external tables or stages)

Storage efficiency and cost





File Format Internal Handling by Snowflake



Snowflake automatically converts all incoming file formats into its internal columnar micro-partition format during COPY INTO





✅ Parquet → Best for analytical workloads and Snowflake-native optimization.
✅ Avro → Best for streaming pipelines or schema-evolving data.
✅ JSON → Use for raw logs / flexible schema inputs.
✅ CSV → Use only when simplicity > performance.
✅ ORC → Use if already in Hadoop ecosystem.





File Format Optimization  techniques:

===========================





Prefer Columnar Formats ---> Use Parquet/ORC for analytical workloads





Optimize File Size  --- > 100–500 MB per file





 Use Compression Wisely ---> SNAPPY or ZSTD preferred





Partition External Data Logically ---> Year/Month/Day directory structure





Leverage Automatic Schema Inference for Semi-structured Data ---> Store in VARIANT column





Schema Evolution --->  Use Avro or Parquet



 



Unloading Data Efficiently ---> Use Parquet + SNAPPY for external sharing





-------------------------------------------------------------------------------------------------------



Staging strategies:





Common Staging Strategies:

==================



1.Direct-to-Snowflake (Internal Staging) --> for  Small or medium-sized data uploads PUT file://local/data.csv @%sales\_table;

COPY INTO sales\_table FROM @%sales\_table FILE\_FORMAT=(TYPE=CSV);



2.External Stage with Data Lake Integration --> for Large-scale enterprise data pipelines from S3, Blob, or GCS

Data Source → Cloud Storage → External Stage → Snowflake Table



3.Multi-Zone Staging (Layered Staging Strategy):  External Stage (S3) -->RAW TABLES (as-is data)-->STG TABLES (transformed)-->CURATED TABLES (analytics-ready



4.Streaming or Incremental Staging : for Real-time or micro-batch ingestion (EventHub, Kafka, Snowpipe)



Data lands in an external stage automatically

Snowpipe auto-ingests new files

Processed via Streams \& Tasks





Stage usage strategies:

===============



1. Use User stage(@~) for adhoc or developer testing cases



2.Use table stage  when loading directly into one table as table stage is tied to table and easy to use



3.Use internal named stage for production batch pipelines for secured and reusable usage as can manage easily



4.Use external stage for enterprise scale pipelines integrated with cloud storage .



5. Use external stage + snowpipe for continuous / streaming data loads as it enables event based auto loading



Stage management strategies:

-----------------------------------



1. Organise files for storage folder wise with valid file paths to manage data partitions and then load into tables.



2. for every file for storage , include date/time in file names for incremental data processing



3. Regularly clean the old /unused files by using the command :  REMOVE @my\_stage/path/prefix;



4. Use rentention policies for extrenal stages



5. Version control : Maintain version control subfolders for rollback operations



6. Apply RBAC to restrict access to sensitive stages



5. Compress and spilit files for parallel load performace





====================================





Performance Tuning for large data sets in snowflake



* Partition pruning (reducing data scanned) --Reduce the number of micro-partitions scanned by means of clustering
* Optimize File Formats \& Staging--When loading large datasets,Use compressed columnar formats and Split large files into smaller chunks(100–250 MB compressed)
* Query Optimization Techniques -- Use SELECT only needed columns/Filter Early/Use Caching/Use Multi-cluster warehouses/Right-size warehouses/Materialized Views/perform Query Profile Analysis/Use Data Sharing \& Cloning Strategically/Monitor \& Tune Continuously
* columnar storage-- for compressed file formats with AVRO/ORC/Parquet files
* Caching and statistics



=========================================





Storage Optimization techniques



* Compression techniques
* 
&nbsp;	Automatic compression : Micropartitions/Automatic Compression Algorithms

        Manual configurable compression: Pre-compression of Staged Files/Data Type Selection/Clustering Keys/Materialized Views/Time Travel/Dropping Unused Objects/Temporary and Transient Tables



* Pruning Approaches:  Micro-Partition Pruning
* 
&nbsp; 

     Type of pruning:  Filter Pruning / LIMIT Pruning / Top-K Pruning / JOIN Pruning



* Stats Generation: 



     Automatic stats generation for ( micro partitions/query pruning /clustering keys with automatic clustering)



============================================







		

