import org.apache.kafka.clients.consumer.ConsumerConfig
import org.apache.kafka.clients.consumer.KafkaConsumer
import org.apache.kafka.common.serialization.StringDeserializer

def props = new Properties()
props.put(ConsumerConfig.BOOTSTRAP_SERVERS_CONFIG, 'localhost:9093')
props.put(ConsumerConfig.GROUP_ID_CONFIG, 'katalon-test-group')
props.put(ConsumerConfig.KEY_DESERIALIZER_CLASS_CONFIG, StringDeserializer.class.getName())
props.put(ConsumerConfig.VALUE_DESERIALIZER_CLASS_CONFIG, StringDeserializer.class.getName())
props.put(ConsumerConfig.AUTO_OFFSET_RESET_CONFIG, 'earliest')

try {
    KafkaConsumer consumer = new KafkaConsumer<>(props)
    consumer.subscribe(['test-topic'])
    println("Kafka Consumer berhasil dibuat dan subscribe ke topic!")
    consumer.close()
} catch (Exception e) {
    println("Kafka Consumer Test selesai: " + e.getMessage())
}