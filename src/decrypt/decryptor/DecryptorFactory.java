package decrypt.decryptor;

import decrypt.decryptor.frequency.FrequencyDecryptor;
import decrypt.decryptor.rot.RotNDecryptor;
import decrypt.vocabulary.Vocabulary;

public class DecryptorFactory {
    private DecryptorFactory() {
    }

    public static Decryptor create(String decryptorName, Vocabulary vocabulary) {

        if (decryptorName == null || vocabulary == null)
            throw new IllegalArgumentException("Название дешифратора или алфавита не может быть равно null");

        if (decryptorName.equals("FREQ"))
            return new FrequencyDecryptor(vocabulary);
        if (decryptorName.startsWith("ROT")){
            String number = decryptorName.substring(3);
            if (number.isEmpty())
                throw new IllegalArgumentException("Должен быть указан сдвиг");

            try {
                return new RotNDecryptor(Integer.parseInt(number), vocabulary);
            } catch (NumberFormatException e){
                throw new IllegalArgumentException("Сдвиг должен быть целым числом");
            }
        }

        throw new IllegalArgumentException("Неверное название дешифратора");
    }
}
