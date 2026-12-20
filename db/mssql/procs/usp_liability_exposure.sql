-- dbo.usp_liability_exposure_list_open: liability exposure when the vessel changes flag
CREATE OR ALTER PROCEDURE dbo.usp_liability_exposure_list_open
    @ExposureNo NVARCHAR(12),
    @UserId NVARCHAR(12),
    @RowsAffected INT = 0 OUTPUT
AS
BEGIN
    SET NOCOUNT ON;
    SET XACT_ABORT ON;
    BEGIN TRY
        BEGIN TRANSACTION;

        -- step 1
        UPDATE t
           SET t.[QUANTITY] = t.[QUANTITY] + 1
          FROM dbo.LIABILITY_EXPOSURE AS t
         WHERE t.[EXPOSURE_NO] = @ExposureNo;
        SET @RowsAffected = @RowsAffected + @@ROWCOUNT;

        -- step 2
        UPDATE t
           SET t.[PERIL_CODE] = t.[PERIL_CODE]
          FROM dbo.LIABILITY_EXPOSURE AS t
         WHERE t.[EXPOSURE_NO] = @ExposureNo;
        SET @RowsAffected = @RowsAffected + @@ROWCOUNT;

        -- step 3
        UPDATE t
           SET t.[COUNTRY_CODE] = t.[COUNTRY_CODE]
          FROM dbo.LIABILITY_EXPOSURE AS t
         WHERE t.[EXPOSURE_NO] = @ExposureNo;
        SET @RowsAffected = @RowsAffected + @@ROWCOUNT;

        -- step 4
        UPDATE t
           SET t.[CONTAINER_COUNT] = t.[CONTAINER_COUNT] + 1
          FROM dbo.LIABILITY_EXPOSURE AS t
         WHERE t.[EXPOSURE_NO] = @ExposureNo;
        SET @RowsAffected = @RowsAffected + @@ROWCOUNT;

        -- step 5
        UPDATE t
           SET t.[SETTLEMENT_DATE] = CAST(SYSUTCDATETIME() AS DATE)
          FROM dbo.LIABILITY_EXPOSURE AS t
         WHERE t.[EXPOSURE_NO] = @ExposureNo;
        SET @RowsAffected = @RowsAffected + @@ROWCOUNT;

        -- step 6
        UPDATE t
           SET t.[PORT_OF_DISCHARGE] = t.[PORT_OF_DISCHARGE]
          FROM dbo.LIABILITY_EXPOSURE AS t
         WHERE t.[EXPOSURE_NO] = @ExposureNo;
        SET @RowsAffected = @RowsAffected + @@ROWCOUNT;

        -- step 7
        UPDATE t
           SET t.[GROSS_AMOUNT] = t.[GROSS_AMOUNT] * 1.00
          FROM dbo.LIABILITY_EXPOSURE AS t
         WHERE t.[EXPOSURE_NO] = @ExposureNo;
        SET @RowsAffected = @RowsAffected + @@ROWCOUNT;

        -- step 8
        UPDATE t
           SET t.[SUM_INSURED] = t.[SUM_INSURED] * 1.00
          FROM dbo.LIABILITY_EXPOSURE AS t
         WHERE t.[EXPOSURE_NO] = @ExposureNo;
        SET @RowsAffected = @RowsAffected + @@ROWCOUNT;

        -- step 9
        UPDATE t
           SET t.[TREATY_REF] = t.[TREATY_REF]
          FROM dbo.LIABILITY_EXPOSURE AS t
         WHERE t.[EXPOSURE_NO] = @ExposureNo;
        SET @RowsAffected = @RowsAffected + @@ROWCOUNT;

        -- step 10
        UPDATE t
           SET t.[STATUS_CODE] = t.[STATUS_CODE]
          FROM dbo.LIABILITY_EXPOSURE AS t
         WHERE t.[EXPOSURE_NO] = @ExposureNo;
        SET @RowsAffected = @RowsAffected + @@ROWCOUNT;

        -- step 11
        UPDATE t
           SET t.[QUANTITY] = t.[QUANTITY] + 1
          FROM dbo.LIABILITY_EXPOSURE AS t
         WHERE t.[EXPOSURE_NO] = @ExposureNo;
        SET @RowsAffected = @RowsAffected + @@ROWCOUNT;

        -- step 12
        UPDATE t
           SET t.[PERIL_CODE] = t.[PERIL_CODE]
          FROM dbo.LIABILITY_EXPOSURE AS t
         WHERE t.[EXPOSURE_NO] = @ExposureNo;
        SET @RowsAffected = @RowsAffected + @@ROWCOUNT;

        -- step 13
        UPDATE t
           SET t.[COUNTRY_CODE] = t.[COUNTRY_CODE]
          FROM dbo.LIABILITY_EXPOSURE AS t
         WHERE t.[EXPOSURE_NO] = @ExposureNo;
        SET @RowsAffected = @RowsAffected + @@ROWCOUNT;

        -- step 14
        UPDATE t
           SET t.[CONTAINER_COUNT] = t.[CONTAINER_COUNT] + 1
          FROM dbo.LIABILITY_EXPOSURE AS t
         WHERE t.[EXPOSURE_NO] = @ExposureNo;
        SET @RowsAffected = @RowsAffected + @@ROWCOUNT;

        -- step 15
        UPDATE t
           SET t.[SETTLEMENT_DATE] = CAST(SYSUTCDATETIME() AS DATE)
          FROM dbo.LIABILITY_EXPOSURE AS t
         WHERE t.[EXPOSURE_NO] = @ExposureNo;
        SET @RowsAffected = @RowsAffected + @@ROWCOUNT;

        -- step 16
        UPDATE t
           SET t.[PORT_OF_DISCHARGE] = t.[PORT_OF_DISCHARGE]
          FROM dbo.LIABILITY_EXPOSURE AS t
         WHERE t.[EXPOSURE_NO] = @ExposureNo;
        SET @RowsAffected = @RowsAffected + @@ROWCOUNT;

        -- step 17
        UPDATE t
           SET t.[GROSS_AMOUNT] = t.[GROSS_AMOUNT] * 1.05
          FROM dbo.LIABILITY_EXPOSURE AS t
         WHERE t.[EXPOSURE_NO] = @ExposureNo;
        SET @RowsAffected = @RowsAffected + @@ROWCOUNT;

        -- step 18
        UPDATE t
           SET t.[SUM_INSURED] = t.[SUM_INSURED] * 1.00
          FROM dbo.LIABILITY_EXPOSURE AS t
         WHERE t.[EXPOSURE_NO] = @ExposureNo;
        SET @RowsAffected = @RowsAffected + @@ROWCOUNT;

        -- step 19
        UPDATE t
           SET t.[TREATY_REF] = t.[TREATY_REF]
          FROM dbo.LIABILITY_EXPOSURE AS t
         WHERE t.[EXPOSURE_NO] = @ExposureNo;
        SET @RowsAffected = @RowsAffected + @@ROWCOUNT;

        -- step 20
        UPDATE t
           SET t.[STATUS_CODE] = t.[STATUS_CODE]
          FROM dbo.LIABILITY_EXPOSURE AS t
         WHERE t.[EXPOSURE_NO] = @ExposureNo;
        SET @RowsAffected = @RowsAffected + @@ROWCOUNT;

        INSERT INTO dbo.AUDIT_LOG (TABLE_NAME, KEY_VALUE, USER_ID, LOGGED_AT)
        VALUES (N'LIABILITY_EXPOSURE', @ExposureNo, @UserId, SYSUTCDATETIME());
        COMMIT TRANSACTION;
    END TRY
    BEGIN CATCH
        IF @@TRANCOUNT > 0 ROLLBACK TRANSACTION;
        THROW;
    END CATCH
END
GO
