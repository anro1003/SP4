public class TestMain {
    public static void main(String[] args)
    {
        YGOProDeckAPITest ygoTest = new YGOProDeckAPITest();
        JSONParserTest parserTest = new JSONParserTest();
        UserTest userTest = new UserTest();
        userTest.doAllTests();
        parserTest.antonJsonV2Test();
        parserTest.createJsonTest();
        parserTest.parseTestData();
        ygoTest.sanityTest();
    }
}
